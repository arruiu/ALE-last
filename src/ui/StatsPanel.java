package ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StatsPanel extends JPanel {
    // Карточка 1: Оформлено за период
    private final JComboBox<String> periodCombo = new JComboBox<>(new String[]{"День", "Неделя", "Месяц", "Год"});
    private final JLabel periodCountLabel = new JLabel("0", SwingConstants.CENTER);

    // Карточка 2: Выручка по тарифу
    private final JComboBox<String> statTariffCombo = new JComboBox<>(new String[]{"Безлим", "Оптимум", "Старт", "Премиум"});
    private final JLabel tariffRevenueLabel = new JLabel("0 ₽", SwingConstants.CENTER);

    // Карточка 3: Топ-3 тарифа
    private final JTextArea top3Area = new JTextArea();

    public StatsPanel() {
        setLayout(new GridLayout(1, 3, 10, 0));

        add(createPeriodCard());
        add(createRevenueCard());
        add(createTop3Card());
    }

    private JPanel createPeriodCard() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBorder(BorderFactory.createTitledBorder("Оформлено за период"));

        JPanel top = new JPanel(new BorderLayout(0, 2));
        top.add(new JLabel("Период"), BorderLayout.NORTH);
        top.add(periodCombo, BorderLayout.CENTER);
        p.add(top, BorderLayout.NORTH);

        periodCountLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        periodCountLabel.setForeground(new Color(51, 122, 183));
        p.add(periodCountLabel, BorderLayout.CENTER);

        JLabel sub = new JLabel("номеров за выбранный период", SwingConstants.CENTER);
        sub.setFont(sub.getFont().deriveFont(Font.PLAIN, 11f));
        p.add(sub, BorderLayout.SOUTH);
        return p;
    }

    private JPanel createRevenueCard() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBorder(BorderFactory.createTitledBorder("Выручка по тарифу"));

        JPanel top = new JPanel(new BorderLayout(0, 2));
        top.add(new JLabel("Тариф"), BorderLayout.NORTH);
        top.add(statTariffCombo, BorderLayout.CENTER);
        p.add(top, BorderLayout.NORTH);

        tariffRevenueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        tariffRevenueLabel.setForeground(new Color(51, 122, 183));
        p.add(tariffRevenueLabel, BorderLayout.CENTER);

        JLabel sub = new JLabel("выручка по выбранному тарифу", SwingConstants.CENTER);
        sub.setFont(sub.getFont().deriveFont(Font.PLAIN, 11f));
        p.add(sub, BorderLayout.SOUTH);
        return p;
    }

    private JPanel createTop3Card() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder("Топ-3 тарифа"));

        top3Area.setEditable(false);
        top3Area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        p.add(new JScrollPane(top3Area), BorderLayout.CENTER);
        return p;
    }

    // Геттеры и обновление
    public String statPeriod() { return (String) periodCombo.getSelectedItem(); }
    public String statTariff() { return (String) statTariffCombo.getSelectedItem(); }
    public void showPeriodCount(int n) { periodCountLabel.setText(String.valueOf(n)); }
    public void showTariffRevenue(int sum) { tariffRevenueLabel.setText(sum + " ₽"); }
    public void showTop3(List<String> lines) {
        top3Area.setText(lines == null ? "" : String.join("\n", lines));
    }
    public JComboBox<String> getPeriodCombo() { return periodCombo; }
    public JComboBox<String> getStatTariffCombo() { return statTariffCombo; }
}

