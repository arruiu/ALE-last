import application.DefaultSimShopService;
import application.SimShopPresenter;
import application.SimShopService;
import infrastructure.InMemorySimSaleRepository;
import ui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 1. Инфраструктура
            InMemorySimSaleRepository repository = new InMemorySimSaleRepository();

            // 2. Сервис (слой application)
            SimShopService service = new DefaultSimShopService(repository);

            // 3. View и Presenter
            MainFrame frame = new MainFrame();
            SimShopPresenter presenter = new SimShopPresenter(service, frame);

            frame.setListener(presenter);
            frame.setVisible(true);
        });
    }
}

