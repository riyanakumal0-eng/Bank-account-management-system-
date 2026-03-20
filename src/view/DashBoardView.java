package view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashBoardView {

    String user;

    public DashBoardView(String user) {
        this.user = user;
    }

    public void start(Stage stage) {

        Button deposit = new Button("Deposit");
        Button withdraw = new Button("Withdraw");
        Button balance = new Button("Balance");
        Button history = new Button("Transaction History");
        Button logout = new Button("Logout");

        deposit.setOnAction(e -> new DepositView(user).start(stage));
        withdraw.setOnAction(e -> new WithdrawView(user).start(stage));
        balance.setOnAction(e -> new BalanceView(user).start(stage));
        history.setOnAction(e -> new TransactionView(user).start(stage));
        logout.setOnAction(e -> new LoginRegisterView().start(stage));

        VBox root = new VBox(10, deposit, withdraw, balance, history, logout);

        stage.setScene(new Scene(root, 300, 300));
        stage.setTitle("Dashboard");
        stage.show();
    }
}