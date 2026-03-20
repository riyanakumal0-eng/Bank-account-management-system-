package view;

import controller.BankController;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DepositView {

    BankController controller = new BankController();
    String user;

    public DepositView(String user) {
        this.user = user;
    }

    public void start(Stage stage) {

        TextField amount = new TextField();
        Button submit = new Button("Deposit");
        Button back = new Button("Back");

        Label msg = new Label();

        submit.setOnAction(e -> {
            String text = amount.getText().trim();
            if (text.isEmpty()) {
                msg.setText("Please enter an amount.");
                return;
            }

            try {
                double amt = Double.parseDouble(text);
                boolean ok = controller.deposit(user, amt);
                if (ok) {
                    double newBalance = controller.getBalance(user);
                    msg.setText("Deposited! New balance: " + newBalance);
                } else {
                    msg.setText("Deposit failed.");
                }
            } catch (NumberFormatException ex) {
                msg.setText("Invalid amount.");
            }
        });

        back.setOnAction(e -> new DashBoardView(user).start(stage));

        VBox root = new VBox(10, amount, submit, msg, back);

        stage.setScene(new Scene(root, 300, 250));
        stage.show();
    }
}