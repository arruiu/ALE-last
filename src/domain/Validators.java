
package domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

public final class Validators {

    private static final Pattern FULL_NAME = Pattern.compile(
            "^\\p{L}+(?:-\\p{L}+)*" +
                    "(?: +\\p{L}+(?:-\\p{L}+)*)+$"
    );

    private static final Pattern PASSPORT_SERIES =
            Pattern.compile("^\\d{4}$");

    private static final Pattern PASSPORT_NUMBER =
            Pattern.compile("^\\d{6}$");

    private static final Pattern DEPARTMENT_CODE =
            Pattern.compile("^\\d{3}-\\d{3}$");

    private static final Pattern DATE_PATTERN =
            Pattern.compile("^\\d{2}\\.\\d{2}\\.\\d{4}$");

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    private Validators() {
    }

    public static boolean isValidFullName(String s) {
        return s != null
                && FULL_NAME.matcher(s.strip()).matches();
    }

    public static boolean isValidPassportSeries(String s) {
        return s != null
                && PASSPORT_SERIES.matcher(s).matches();
    }

    public static boolean isValidPassportNumber(String s) {
        return s != null
                && PASSPORT_NUMBER.matcher(s).matches();
    }

    public static boolean isValidDepartmentCode(String s) {
        return s != null
                && DEPARTMENT_CODE.matcher(s).matches();
    }

    public static boolean isValidPhone(String s) {
        return PhoneNormalizer.isValid(s);
    }

    public static boolean isValidDate(String s) {
        if (s == null || !DATE_PATTERN.matcher(s).matches()) {
            return false;
        }

        try {
            LocalDate.parse(s, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
