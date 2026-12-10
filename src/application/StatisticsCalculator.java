package application;

import domain.SimSale;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class StatisticsCalculator {
    private static final LocalDate STUDY_DATE  = LocalDate.of(2026, 12, 3);
    private static final LocalDate WEEK_START  = STUDY_DATE.minusDays(6);
    private static final int       STUDY_YEAR  = STUDY_DATE.getYear();
    private static final int       STUDY_MONTH = STUDY_DATE.getMonthValue();


    public int countPeriod(List<SimSale> list, String period) {

        if (list == null || list.isEmpty() || period == null) {
            return 0;
        }

        return (int) list.stream().filter(s -> {

            LocalDate d = s.date();

            return switch (period) {
                case "День" -> d.equals(STUDY_DATE);

                case "Неделя" ->
                        !d.isBefore(WEEK_START)
                                && !d.isAfter(STUDY_DATE);

                case "Месяц" ->
                        d.getYear() == STUDY_YEAR
                                && d.getMonthValue() == STUDY_MONTH;

                case "Год" ->
                        d.getYear() == STUDY_YEAR;

                default -> false;
            };

        }).count();
    }


    public int revenue(List<SimSale> list) {
        if (list == null) return 0;
        return list.stream().mapToInt(SimSale::price).sum();
    }

    public String average(List<SimSale> list) {
        if (list == null || list.isEmpty()) return "—";
        return String.format(Locale.US, "%.2f", (double) revenue(list) / list.size());
    }

    public int revenueByTariff(List<SimSale> list, String tariff) {
        if (list == null) return 0;
        return list.stream().filter(s -> s.tariff().equals(tariff)).mapToInt(SimSale::price).sum();
    }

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

    public int uniqueClients(List<SimSale> list) {
        if (list == null) return 0;
        return (int) list.stream()
                .map(s -> s.passportSeries() + ":" + s.passportNumber())
                .distinct()
                .count();
    }
}
