package domain;

import java.util.Map;

public class Tariffs {
    public static final Map<String, Integer> PRICES = Map.of(
            "Старт",    300,
            "Оптимум",  500,
            "Безлим",   900,
            "Премиум", 1500);
}