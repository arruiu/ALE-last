package ui;

import domain.SimSale;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class SimSaleTableModel extends AbstractTableModel {
    private final String[] columns = {"№", "Дата", "ФИО", "Телефон", "Тариф", "Цена ₽", "Паспорт"};
    private List<SimSale> data = new ArrayList<>();

    public void setData(List<SimSale> data) {
        this.data = (data != null) ? data : new ArrayList<>();
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return columns.length; }
    @Override public String getColumnName(int column) { return columns[column]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        SimSale s = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> rowIndex + 1; // №
            case 1 -> s.date() != null ? s.date().toString() : "";
            case 2 -> s.fullName();
            case 3 -> s.phone();
            case 4 -> s.tariff();
            case 5 -> s.price();
            case 6 -> (s.passportSeries() != null ? s.passportSeries() : "") + " " +
                    (s.passportNumber() != null ? s.passportNumber() : "");
            default -> "";
        };
    }

    // Таблица только для чтения — isCellEditable не переопределяем (по умолчанию false)
}

