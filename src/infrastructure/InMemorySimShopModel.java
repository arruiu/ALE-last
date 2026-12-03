package infrastructure;

import domain.SimSale;
import domain.SimShopModel;
import java.util.List;

public class InMemorySimShopModel implements SimShopModel {
    @Override
    public List<SimSale> filtered(String tariff, String nameQuery) {
        return List.of(); // B заменит на логику
    }

    @Override
    public String tryAdd(String fullName, String series, String number, String code,
                         String phone, String dateText, String tariff) {
        return null; // null = успех
    }

    @Override
    public int countPeriod(List<SimSale> list, String period) { return 0; }
    @Override
    public int revenue(List<SimSale> list) { return 0; }
    @Override
    public String average(List<SimSale> list) { return "0.00"; }
    @Override
    public int revenueByTariff(List<SimSale> list, String tariff) { return 0; }
    @Override
    public List<String> top3(List<SimSale> list) { return List.of(); }
    @Override
    public int uniqueClients(List<SimSale> list) { return 0; }
}

