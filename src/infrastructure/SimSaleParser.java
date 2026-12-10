
package infrastructure;

import domain.PhoneNormalizer;
import domain.SimSale;
import domain.Validators;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Map;
import java.util.Objects;

public class SimSaleParser {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    private final Map<String, Integer> prices;

    public SimSaleParser(Map<String, Integer> prices) {
        this.prices = Objects.requireNonNull(prices);
    }

    public SimSale parse(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }

        String[] parts = line.split(";", -1);

        if (parts.length != 7) {
            return null;
        }

        String dateText = parts[0].strip();
        String fullName = parts[1].strip();
        String series = parts[2].strip();
        String number = parts[3].strip();
        String code = parts[4].strip();
        String phone = parts[5].strip();
        String tariff = parts[6].strip();

        if (!Validators.isValidDate(dateText)) {
            return null;
        }

        if (!Validators.isValidFullName(fullName)) {
            return null;
        }

        if (!Validators.isValidPassportSeries(series)) {
            return null;
        }

        if (!Validators.isValidPassportNumber(number)) {
            return null;
        }

        if (!Validators.isValidDepartmentCode(code)) {
            return null;
        }

        String normalizedPhone = PhoneNormalizer.normalize(phone);

        if (normalizedPhone == null) {
            return null;
        }

        Integer price = prices.get(tariff);

        if (price == null) {
            return null;
        }

        LocalDate date = LocalDate.parse(dateText, FMT);

        return new SimSale(
                date,
                fullName,
                series,
                number,
                code,
                normalizedPhone,
                tariff,
                price
        );
    }
}
