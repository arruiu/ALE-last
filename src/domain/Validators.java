package domain;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Validators {
    public static boolean isValidFullName(String s) {
        if (s == null || s.isBlank()) return false;
        return s.trim().matches("^[А-Яа-яЁёA-Za-z]+(?:[\\s-][А-Яа-яЁёA-Za-z]+)+$");
    }

    public static boolean isValidPassportSeries(String s) {
        return s != null && s.matches("^\\d{4}$");
    }

    public static boolean isValidPassportNumber(String s) {
        return s != null && s.matches("^\\d{6}$");
    }

    public static boolean isValidDepartmentCode(String s) {
        return s != null && s.matches("^\\d{3}-\\d{3}$");
    }

    /**
     * Проверяет, что в строке можно "выловить" валидный российский номер.
     * Разрешаем любой формат (пробелы, скобки, дефисы), но требуем 10 или 11 цифр.
     */
    public static boolean isValidPhone(String s) {
        if (s == null || s.isBlank()) return false;
        String digitsOnly = s.replaceAll("[^0-9]", "");

        if (digitsOnly.length() == 11) {
            return digitsOnly.startsWith("7") || digitsOnly.startsWith("8");
        }
        return digitsOnly.length() == 10;
    }

    /**
     * Приводит любой ввод к каноничному виду +7XXXXXXXXXX.
     */
    public static String normalizePhone(String s) {
        if (s == null || s.isBlank()) return null;

        String digits = s.replaceAll("[^0-9]", "");

        if (digits.length() == 11 && digits.startsWith("8")) {
            digits = "7" + digits.substring(1);
        } else if (digits.length() == 10) {
            digits = "7" + digits;
        }
        return "+" + digits;
    }

    public static boolean isValidDate(String s) {
        if (s == null || !s.matches("^\\d{2}\\.\\d{2}\\.\\d{4}$")) return false;
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);
            LocalDate.parse(s, fmt);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}

