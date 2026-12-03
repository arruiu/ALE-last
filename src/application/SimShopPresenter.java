package application;

import domain.SimShopListener;
import domain.SimShopModel;
import domain.SimShopView;

public class SimShopPresenter implements SimShopListener {
    private final SimShopModel model;
    private final SimShopView view;

    public SimShopPresenter(SimShopModel model, SimShopView view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void onAdd() {
        // TODO: Шаг 3 — вызов model.tryAdd, обновление view
    }

    @Override
    public void onFilterChanged() {
        // TODO: Шаг 3
    }

    @Override
    public void onPeriodChanged() {
        // TODO: Шаг 3
    }

    @Override
    public void onStatTariffChanged() {
        // TODO: Шаг 3
    }
}

