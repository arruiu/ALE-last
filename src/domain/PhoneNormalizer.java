
package domain;

import java.util.regex.Pattern;

public final class PhoneNormalizer {

    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^(?:(?:\\+7|[78])[ -]?)?" +
                    "(?:\\d{3}|\\(\\d{3}\\))[ -]?" +
                    "\\d{3}[ -]?\\d{2}[ -]?\\d{2}$"
    );

    private PhoneNormalizer() {
    }

    /**
     * Проверяет допустимый формат телефонного номера.
     */
    public static boolean isValid(String phone) {
        return phone != null
                && PHONE_PATTERN.matcher(phone.strip()).matches();
    }

    /**
     * Приводит номер к единому формату +7XXXXXXXXXX.
     * Возвращает null, если номер некорректен.
     */
    public static String normalize(String phone) {
        if (!isValid(phone)) {
            return null;
        }

        String digits = phone.replaceAll("[^0-9]", "");

        if (digits.length() == 10) {
            return "+7" + digits;
        }

        return "+7" + digits.substring(1);
    }
}

