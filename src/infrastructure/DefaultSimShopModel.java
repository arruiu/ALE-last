package infrastructure;

import domain.SimSale;
import domain.SimSaleRepository;
import domain.SimShopModel;
import domain.Validators;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.*;
import java.util.stream.Collectors;

public class DefaultSimShopModel implements SimShopModel {

    private static final LocalDate STUDY_DATE  = LocalDate.of(2026, 12, 3);
    private static final LocalDate WEEK_START  = STUDY_DATE.minusDays(6);
    private static final int       STUDY_YEAR  = STUDY_DATE.getYear();
    private static final int       STUDY_MONTH = STUDY_DATE.getMonthValue();

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    public static final Map<String, Integer> PRICES = Map.of(
            "Старт",    300,
            "Оптимум",  500,
            "Безлим",   900,
            "Премиум", 1500);

    public static final String[] START_DATA = {
            "03.12.2026; Анна Смирнова; 4512; 123456; 450-001; +79121234567; Безлим",
            "03.12.2026; Иван Петров; 4512; 234567; 450-002; +79121234568; Старт",
            "03.12.2026; Ольга Иванова; 4513; 345678; 450-003; +79031112233; Оптимум",
            "01.12.2026; Пётр Соколов; 4513; 456789; 450-004; +79031112234; Премиум",
            "28.11.2026; Мария Лебедева; 4514; 567890; 450-005; +79129998877; Безлим",
            "27.11.2026; Дмитрий Ким; 4514; 678901; 450-006; +79035556677; Старт",
            "20.11.2026; Сергей Волков; 4515; 789012; 450-007; +79261112233; Оптимум",
            "15.10.2026; Елена Морозова; 4515; 890123; 450-008; +79261112234; Безлим",
            "05.03.2026; Анна Смирнова; 4512; 123456; 450-001; +79121234569; Премиум",
            "12.12.2025; Иван Петров; 4512; 234567; 450-002; +79121234570; Старт",
            "02.12.2026; Артём Новиков; 4516; 901234; 450-009; +79811112233; Оптимум",
            "03.12.2026; Артём Новиков; 4516; 901234; 450-009; +79811112234; Безлим"
    };

    private final SimSaleRepository repository;

    public DefaultSimShopModel(SimSaleRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<SimSale> filtered(String tariff, String nameQuery) {
        return repository.findAll().stream()
                .filter(s -> tariff == null || "Все".equals(tariff) || s.tariff().equals(tariff))
                .filter(s -> nameQuery == null || nameQuery.isEmpty() ||
                        s.fullName().toLowerCase(Locale.ROOT).contains(nameQuery.toLowerCase(Locale.ROOT)))
                .collect(Collectors.toList());
    }

    @Override
    public String tryAdd(String fullName, String series, String number, String code,
                         String phone, String dateText, String tariff) {
        if (!Validators.isValidFullName(fullName)) return "ФИО: минимум два слова, только буквы и дефис";
        if (!Validators.isValidPassportSeries(series)) return "Серия паспорта: ровно 4 цифры";
        if (!Validators.isValidPassportNumber(number)) return "Номер паспорта: ровно 6 цифр";
        if (!Validators.isValidDepartmentCode(code)) return "Код подразделения: формат XXX-XXX";
        if (!Validators.isValidPhone(phone)) return "Телефон: введите корректный номер (10 или 11 цифр)";
        if (!Validators.isValidDate(dateText)) return "Дата: формат ДД.ММ.ГГГГ и существование даты";

        Integer price = PRICES.get(tariff);
        if (price == null) return "Тариф: неизвестный тариф";

        String normalizedPhone = Validators.normalizePhone(phone);

        if (repository.existsByPhone(normalizedPhone)) {
            return "Телефон: этот номер уже оформлен";
        }

        LocalDate date = LocalDate.parse(dateText, FMT);
        repository.add(new SimSale(date, fullName.trim(), series.trim(), number.trim(), code.trim(), normalizedPhone, tariff, price));
        return null;
    }

    @Override
    public int countPeriod(List<SimSale> list, String period) {
        if (list == null || list.isEmpty()) return 0;
        return (int) list.stream().filter(s -> {
            LocalDate d = s.date();
            return switch (period) {
                case "День" -> d.equals(STUDY_DATE);
                case "Неделя" -> !d.isBefore(WEEK_START) && !d.isAfter(STUDY_DATE);
                case "Месяц" -> d.getYear() == STUDY_YEAR && d.getMonthValue() == STUDY_MONTH;
                case "Год" -> d.getYear() == STUDY_YEAR;
                default -> false;
            };
        }).count();
    }

    @Override
    public int revenue(List<SimSale> list) {
        if (list == null) return 0;
        return list.stream().mapToInt(SimSale::price).sum();
    }

    @Override
    public String average(List<SimSale> list) {
        if (list == null || list.isEmpty()) return "—";
        return String.format(Locale.US, "%.2f", (double) revenue(list) / list.size());
    }

    @Override
    public int revenueByTariff(List<SimSale> list, String tariff) {
        if (list == null) return 0;
        return list.stream().filter(s -> s.tariff().equals(tariff)).mapToInt(SimSale::price).sum();
    }

    @Override
    public List<String> top3(List<SimSale> list) {
        if (list == null || list.isEmpty()) return List.of();
        Map<String, Long> counts = list.stream()
                .collect(Collectors.groupingBy(SimSale::tariff, Collectors.counting()));

        return counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .map(e -> e.getKey() + " — " + e.getValue())
                .collect(Collectors.toList());
    }

    @Override
    public int uniqueClients(List<SimSale> list) {
        if (list == null) return 0;
        return (int) list.stream()
                .map(s -> s.passportSeries() + ":" + s.passportNumber())
                .distinct()
                .count();
    }
}

