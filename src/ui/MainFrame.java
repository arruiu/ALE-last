package ui;

import domain.SimSale;
import domain.SimShopListener;
import domain.SimShopView;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame implements SimShopView {
    private final FormPanel formPanel = new FormPanel();
    private final FilterPanel filterPanel = new FilterPanel();
    private final TablePanel tablePanel = new TablePanel();
    private final StatsPanel statsPanel = new StatsPanel();
    private final JLabel statusLabel = new JLabel(" ");
    private final JLabel uniqueLabel = new JLabel("Уникальных клиентов: 0");

    public MainFrame() {
        setTitle("Салон связи — оформление SIM-карт");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // Центр — всё, что тянется
        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.add(formPanel, BorderLayout.NORTH);
        center.add(filterPanel, BorderLayout.CENTER);

        JPanel southOfCenter = new JPanel(new BorderLayout(8, 8));
        southOfCenter.add(tablePanel, BorderLayout.CENTER);
        southOfCenter.add(statsPanel, BorderLayout.SOUTH);

        center.add(southOfCenter, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        // Низ — строка состояния
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        statusBar.add(statusLabel, BorderLayout.WEST);
        statusBar.add(uniqueLabel, BorderLayout.EAST);
        add(statusBar, BorderLayout.SOUTH);
    }

    // Подключение слушателя (презентера)
    public void setListener(SimShopListener listener) {
        formPanel.getAddButton().addActionListener(e -> listener.onAdd());
        filterPanel.getTariffCombo().addActionListener(e -> listener.onFilterChanged());
        filterPanel.getNameField().addActionListener(e -> listener.onFilterChanged());
        statsPanel.getPeriodCombo().addActionListener(e -> listener.onPeriodChanged());
        statsPanel.getStatTariffCombo().addActionListener(e -> listener.onStatTariffChanged());
    }

    // ===== Реализация SimShopView =====
    @Override public String[] formValues() { return formPanel.formValues(); }
    @Override public String filterTariff() { return filterPanel.filterTariff(); }
    @Override public String filterName() { return filterPanel.filterName(); }
    @Override public String statPeriod() { return statsPanel.statPeriod(); }
    @Override public String statTariff() { return statsPanel.statTariff(); }

    @Override public void showTable(List<SimSale> list) {
        tablePanel.setData(list);
        filterPanel.setInfo(list.size(), list.size()); // временно, B даст total
    }
    @Override public void showStatus(int shown, int total, int revenue, String average) {
        statusLabel.setText("Записей: " + shown + "  Выручка: " + revenue + " ₽  Средний чек: " + average);
    }
    @Override public void showPeriodCount(int n) { statsPanel.showPeriodCount(n); }
    @Override public void showTariffRevenue(int sum) { statsPanel.showTariffRevenue(sum); }
    @Override public void showTop3(List<String> lines) { statsPanel.showTop3(lines); }
    @Override public void showUnique(int n) { uniqueLabel.setText("Уникальных клиентов: " + n); }

    @Override public void showError(String message) { formPanel.setError(message); }
    @Override public void clearError() { formPanel.clearError(); }
}

