package application;
import domain.SimSale;
import java.util.List;

public interface SimShopService {
    // Бизнес-сценарии
    List<SimSale> getFilteredSales(String tariff, String nameQuery);
    String addSale(String fullName, String series, String number, String code,
                   String phone, String dateText, String tariff);

    // Аналитика (по отфильтрованному списку)
    int countPeriod(List<SimSale> list, String period);
    int revenue(List<SimSale> list);
    String average(List<SimSale> list);
    int revenueByTariff(List<SimSale> list, String tariff);
    List<String> top3(List<SimSale> list);
    int uniqueClients(List<SimSale> list);

    // Для строки состояния "Показано N из M"
    int getTotalCount();
}

