package view;

import controller.BankController;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import model.TransactionRecord;

import java.util.List;

public class TransactionView {

    BankController controller = new BankController();
    String user;

    public TransactionView(String user) {
        this.user = user;
    }

    public void start(Stage stage) {

        TextArea area = new TextArea();

        List<TransactionRecord> history = controller.getHistory(user);
        if (history.isEmpty()) {
            area.setText("No transactions found.");
        } else {
            for (TransactionRecord tr : history) {
                area.appendText(tr.getType() + " - " + tr.getAmount() + " - " + tr.getDate() + "\n");
            }
        }

        Button back = new Button("Back");
        back.setOnAction(e -> new DashBoardView(user).start(stage));

        VBox root = new VBox(10, area, back);

        stage.setScene(new Scene(root, 400, 300));
        stage.show();
    }
}