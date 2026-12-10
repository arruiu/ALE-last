
package domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Tariffs {

    public static final Map<String, Integer> PRICES;

    public static final List<String> NAMES;

    static {
        Map<String, Integer> prices = new LinkedHashMap<>();

        prices.put("Безлим", 900);
        prices.put("Оптимум", 500);
        prices.put("Старт", 300);
        prices.put("Премиум", 1500);

        PRICES = Collections.unmodifiableMap(prices);
        NAMES = List.copyOf(PRICES.keySet());
    }

    private Tariffs() {
    }

    /**
     * Возвращает цену тарифа или null,
     * если тариф отсутствует.
     */
    public static Integer getPrice(String tariff) {
        if (tariff == null || tariff.isBlank()) {
            return null;
        }

        return PRICES.get(tariff);
    }
}
