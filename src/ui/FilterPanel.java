package ui;

import javax.swing.*;
import java.awt.*;

public class FilterPanel extends JPanel {
    private final JComboBox<String> tariffCombo = new JComboBox<>(new String[]{"Все", "Безлим", "Оптимум", "Старт", "Премиум"});
    private final JTextField nameField = new JTextField();
    private final JLabel infoLabel = new JLabel("Показано 0 из 0 записей");

    public FilterPanel() {
        setLayout(new BorderLayout(10, 0));
        setBorder(BorderFactory.createEtchedBorder());

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        left.add(new JLabel("Тариф:"));
        left.add(tariffCombo);
        left.add(new JLabel("ФИО содержит:"));
        nameField.setPreferredSize(new Dimension(180, 24));
        left.add(nameField);
        left.add(new JLabel("Пересчёт автоматический"));

        add(left, BorderLayout.WEST);
        add(infoLabel, BorderLayout.EAST);
    }

    public String filterTariff() { return (String) tariffCombo.getSelectedItem(); }
    public String filterName() { return nameField.getText().trim(); }
    public void setInfo(int shown, int total) {
        infoLabel.setText("Показано " + shown + " из " + total + " записей");
    }
    public JComboBox<String> getTariffCombo() { return tariffCombo; }
    public JTextField getNameField() { return nameField; }
}