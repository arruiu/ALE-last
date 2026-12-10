
import application.DefaultSimShopService;
import application.SimShopFilter;
import application.SimShopPresenter;
import application.SimShopService;
import application.StatisticsCalculator;

import domain.SimSaleRepository;
import infrastructure.InMemorySimSaleRepository;
import ui.MainFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // 1. Создание репозитория
            SimSaleRepository repository =
                    new InMemorySimSaleRepository();

            // 2. Создание компонентов бизнес-логики
            SimShopFilter filter = new SimShopFilter();
            StatisticsCalculator calculator = new StatisticsCalculator();

            // 3. Внедрение зависимостей в сервис
            SimShopService service = new DefaultSimShopService(
                    repository,
                    filter,
                    calculator
            );

            // 4. Создание представления и презентера
            MainFrame frame = new MainFrame();
            SimShopPresenter presenter = new SimShopPresenter(service, frame);

            // 5. Подключение обработчиков
            frame.setListener(presenter);

            // 6. Отображение окна
            frame.setVisible(true);
        });
    }
}
