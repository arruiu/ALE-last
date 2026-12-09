package application;
import domain.SimSale;
import domain.SimShopModel;
import ui.SimShopView;

import java.util.List;

public class SimShopPresenter implements SimShopListener {
    private final SimShopModel model;
    private final SimShopView view;

    public SimShopPresenter(SimShopModel model, SimShopView view) {
        this.model = model;
        this.view = view;
        refreshAll(); // Первичная загрузка данных
    }

    @Override
    public void onAdd() {
        String[] values = view.formValues();
        String error = model.tryAdd(values[0], values[1], values[2], values[3], values[4], values[5], values[6]);

        if (error == null) {
            view.clearError();
            refreshAll(); // Обновляем таблицу и статистику
        } else {
            view.showError(error);
        }
    }

    @Override
    public void onFilterChanged() {
        refreshAll(); // При смене фильтра пересчитываем всё
    }

    @Override
    public void onPeriodChanged() {
        refreshPeriodCount();
    }

    @Override
    public void onStatTariffChanged() {
        refreshTariffRevenue();
    }

    // --- Вспомогательные методы обновления ---

    private void refreshAll() {
        refreshTable();
        refreshStatus();
        refreshPeriodCount();
        refreshTariffRevenue();
        refreshTop3();
        refreshUnique();
    }

    private void refreshTable() {
        List<SimSale> list = model.filtered(view.filterTariff(), view.filterName());
        view.showTable(list);
    }

    private void refreshStatus() {
        // Получаем отфильтрованный список
        List<SimSale> list = model.filtered(view.filterTariff(), view.filterName());
        // Получаем полный список (для "Показано N из M")
        List<SimSale> all = model.filtered("Все", "");

        view.showStatus(list.size(), all.size(), model.revenue(list), model.average(list));
    }

    private void refreshPeriodCount() {
        List<SimSale> list = model.filtered(view.filterTariff(), view.filterName());
        view.showPeriodCount(model.countPeriod(list, view.statPeriod()));
    }

    private void refreshTariffRevenue() {
        List<SimSale> list = model.filtered(view.filterTariff(), view.filterName());
        view.showTariffRevenue(model.revenueByTariff(list, view.statTariff()));
    }

    private void refreshTop3() {
        List<SimSale> list = model.filtered(view.filterTariff(), view.filterName());
        view.showTop3(model.top3(list));
    }

    private void refreshUnique() {
        List<SimSale> list = model.filtered(view.filterTariff(), view.filterName());
        view.showUnique(model.uniqueClients(list));
    }
}

