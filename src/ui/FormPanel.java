package ui;

import javax.swing.*;
import java.awt.*;


public class FormPanel extends JPanel {
    private final JTextField fullNameField = new JTextField();
    private final JTextField seriesField = new JTextField();
    private final JTextField numberField = new JTextField();
    private final JTextField codeField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JTextField dateField = new JTextField();
    private final JComboBox<String> tariffCombo = new JComboBox<>(new String[]{"Безлим", "Оптимум", "Старт", "Премиум"});
    private final JButton addButton = new JButton("Оформить");
    private final JLabel errorLabel = new JLabel(" ");

    public FormPanel() {
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createTitledBorder("Новое оформление"));

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Строка 0: ФИО | Серия | Номер | Код
        addField(grid, gbc, 0, 0, "ФИО клиента", fullNameField, 1.0);
        addField(grid, gbc, 0, 1, "Серия паспорта", seriesField, 0.6);
        addField(grid, gbc, 0, 2, "Номер паспорта", numberField, 0.8);
        addField(grid, gbc, 0, 3, "Код подразделения", codeField, 0.8);

        // Строка 1: Телефон | Дата | Тариф | Кнопка | Ошибка
        addField(grid, gbc, 1, 0, "Номер телефона", phoneField, 1.0);
        addField(grid, gbc, 1, 1, "Дата оформления", dateField, 0.6);
        addField(grid, gbc, 1, 2, "Тариф", tariffCombo, 0.8);

        gbc.gridx = 3; gbc.gridy = 1; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        grid.add(addButton, gbc);

        gbc.gridx = 4; gbc.gridy = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        errorLabel.setForeground(Color.RED);
        grid.add(errorLabel, gbc);

        add(grid, BorderLayout.CENTER);

        // Увеличиваем кнопку и делаем её синей (как на макете)
        addButton.setBackground(new Color(51, 122, 183));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
    }

    private void addField(JPanel parent, GridBagConstraints gbc, int row, int col,
                          String label, JComponent field, double weight) {
        JPanel p = new JPanel(new BorderLayout(0, 2));
        p.add(new JLabel(label), BorderLayout.NORTH);
        p.add(field, BorderLayout.CENTER);
        gbc.gridx = col; gbc.gridy = row; gbc.weightx = weight;
        parent.add(p, gbc);
    }

    // Геттеры для презентера
    public String[] formValues() {
        return new String[]{
                fullNameField.getText().trim(),
                seriesField.getText().trim(),
                numberField.getText().trim(),
                codeField.getText().trim(),
                phoneField.getText().trim(),
                dateField.getText().trim(),
                (String) tariffCombo.getSelectedItem()
        };
    }

    public JButton getAddButton() { return addButton; }
    public void setError(String message) { errorLabel.setText(message == null ? " " : message); }
    public void clearError() { errorLabel.setText(" "); }
    public void clearFields() {
        fullNameField.setText(""); seriesField.setText(""); numberField.setText("");
        codeField.setText(""); phoneField.setText(""); dateField.setText("");
        clearError();
    }
}

