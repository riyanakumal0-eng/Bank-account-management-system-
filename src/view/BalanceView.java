package view;

import controller.BankController;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BalanceView {

    BankController controller = new BankController();
    String user;

    public BalanceView(String user) {
        this.user = user;
    }

    public void start(Stage stage) {

        Label balance = new Label("Balance: " + controller.getBalance(user));

        Button back = new Button("Back");
        back.setOnAction(e -> new DashBoardView(user).start(stage));

        VBox root = new VBox(10, balance, back);

        stage.setScene(new Scene(root, 300, 200));
        stage.show();
    }
}