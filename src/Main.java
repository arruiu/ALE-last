import application.SimShopPresenter;
import domain.SimShopModel;
import infrastructure.DefaultSimShopModel;
import infrastructure.InMemorySimSaleRepository;
import ui.MainFrame;

import javax.swing.*;



void main() {
    SwingUtilities.invokeLater(() -> {
        // 1. Создаем инфраструктуру (хранилище)
        InMemorySimSaleRepository repository = new InMemorySimSaleRepository();

        // 2. Создаем модель, передавая ей хранилище
        SimShopModel model = new DefaultSimShopModel(repository);

        // 3. Создаем View и Presenter
        MainFrame frame = new MainFrame();
        SimShopPresenter presenter = new SimShopPresenter(model, frame);

        frame.setListener(presenter);
        frame.setVisible(true);
    });
}

