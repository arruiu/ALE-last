package domain;

import java.util.List;

public interface SimShopModel {
    List<SimSale> filtered(String tariff, String nameQuery);
    String tryAdd(String fullName, String series, String number, String code,
                  String phone, String dateText, String tariff);
    int countPeriod(List<SimSale> list, String period);
    int revenue(List<SimSale> list);
    String average(List<SimSale> list);
    int revenueByTariff(List<SimSale> list, String tariff);
    List<String> top3(List<SimSale> list);
    int uniqueClients(List<SimSale> list);
}

