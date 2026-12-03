package ui;

import domain.SimSale;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TablePanel extends JPanel {
    private final SimSaleTableModel tableModel = new SimSaleTableModel();
    private final JTable table = new JTable(tableModel);

    public TablePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Журнал оформлений (только чтение)"));

        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);
        table.setRowHeight(24);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void setData(List<SimSale> data) { tableModel.setData(data); }
    public SimSaleTableModel getTableModel() { return tableModel; }
}
