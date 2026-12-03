//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import application.SimShopPresenter;
import domain.SimShopModel;
import infrastructure.InMemorySimShopModel;
import ui.MainFrame;

import javax.swing.*;


void main() {
    SwingUtilities.invokeLater(() -> {
        SimShopModel model = new InMemorySimShopModel();
        MainFrame frame = new MainFrame();
        SimShopPresenter presenter = new SimShopPresenter(model, frame);
        frame.setListener(presenter);
        frame.setVisible(true);
    });
}

