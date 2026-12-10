
package application;

import domain.PhoneNormalizer;
import domain.SimSale;
import domain.SimSaleRepository;
import domain.Tariffs;
import domain.Validators;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Objects;

public class DefaultSimShopService implements SimShopService {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    private final SimSaleRepository repository;
    private final SimShopFilter filter;
    private final StatisticsCalculator calculator;

    public DefaultSimShopService(
            SimSaleRepository repository,
            SimShopFilter filter,
            StatisticsCalculator calculator
    ) {
        this.repository = Objects.requireNonNull(repository);
        this.filter = Objects.requireNonNull(filter);
        this.calculator = Objects.requireNonNull(calculator);
    }

    @Override
    public List<SimSale> getFilteredSales(
            String tariff,
            String nameQuery
    ) {
        return filter.filter(
                repository.findAll(),
                tariff,
                nameQuery
        );
    }

    @Override
    public String addSale(
            String fullName,
            String series,
            String number,
            String code,
            String phone,
            String dateText,
            String tariff
    ) {
        if (!Validators.isValidFullName(fullName)) {
            return "ФИО: минимум два слова, только буквы и дефис";
        }

        if (!Validators.isValidPassportSeries(series)) {
            return "Серия паспорта: ровно 4 цифры";
        }

        if (!Validators.isValidPassportNumber(number)) {
            return "Номер паспорта: ровно 6 цифр";
        }

        if (!Validators.isValidDepartmentCode(code)) {
            return "Код подразделения: формат XXX-XXX";
        }

        String normalizedPhone = PhoneNormalizer.normalize(phone);

        if (normalizedPhone == null) {
            return "Телефон: некорректный формат номера";
        }

        if (!Validators.isValidDate(dateText)) {
            return "Дата: формат ДД.ММ.ГГГГ и существование даты";
        }

        Integer price = Tariffs.getPrice(tariff);

        if (price == null) {
            return "Тариф: выберите корректный тариф";
        }

        if (repository.existsByPhone(normalizedPhone)) {
            return "Телефон: этот номер уже оформлен";
        }

        LocalDate date = LocalDate.parse(dateText, FMT);

        SimSale sale = new SimSale(
                date,
                fullName.strip(),
                series,
                number,
                code,
                normalizedPhone,
                tariff,
                price
        );

        repository.add(sale);

        return null;
    }

    @Override
    public int countPeriod(List<SimSale> list, String period) {
        return calculator.countPeriod(list, period);
    }

    @Override
    public int revenue(List<SimSale> list) {
        return calculator.revenue(list);
    }

    @Override
    public String average(List<SimSale> list) {
        return calculator.average(list);
    }

    @Override
    public int revenueByTariff(List<SimSale> list, String tariff) {
        return calculator.revenueByTariff(list, tariff);
    }

    @Override
    public List<String> top3(List<SimSale> list) {
        return calculator.top3(list);
    }

    @Override
    public int uniqueClients(List<SimSale> list) {
        return calculator.uniqueClients(list);
    }

    @Override
    public int getTotalCount() {
        return repository.findAll().size();
    }
}
