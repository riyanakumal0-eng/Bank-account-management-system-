package main;

import javafx.application.Application;
import javafx.stage.Stage;
import view.LoginRegisterView;

public class MainExtendsApplication extends Application {

    @Override
    public void start(Stage stage) {
        // DB/tables will be created automatically when DBConnection is first used.
        new LoginRegisterView().start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}