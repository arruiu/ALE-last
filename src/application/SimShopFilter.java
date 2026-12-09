package application;
import domain.SimSale;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class SimShopFilter {
    public List<SimSale> filter(List<SimSale> allSales, String tariff, String nameQuery) {
        return allSales.stream()
                .filter(s -> tariff == null || "Все".equals(tariff) || s.tariff().equals(tariff))
                .filter(s -> nameQuery == null || nameQuery.isEmpty() ||
                        s.fullName().toLowerCase(Locale.ROOT).contains(nameQuery.toLowerCase(Locale.ROOT)))
                .collect(Collectors.toList());
    }
}
