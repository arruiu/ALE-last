package infrastructure;

import domain.SimSale;
import domain.Validators;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Map;

public class SimSaleParser {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final Map<String, Integer> prices;

    public SimSaleParser(Map<String, Integer> prices) {
        this.prices = prices;
    }

    public SimSale parse(String line) {
        if (line == null || line.isBlank()) return null;

        String[] p = line.split(";", -1);
        if (p.length != 7) return null;

        try {
            LocalDate date = LocalDate.parse(p[0].trim(), FMT);
            String fullName = p[1].trim();
            String series = p[2].trim();
            String number = p[3].trim();
            String code = p[4].trim();
            String phone = Validators.normalizePhone(p[5].trim()); // Нормализуем и здесь
            if (phone == null) return null;

            String tariff = p[6].trim();
            Integer price = prices.get(tariff);
            if (price == null) return null;

            return new SimSale(date, fullName, series, number, code, phone, tariff, price);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}

