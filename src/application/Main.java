package application;

import javafx.application.Application;
import javafx.stage.Stage;
import view.LoginRegisterView;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        System.out.println("Application Started");

        // Open Login/Register Page
        LoginRegisterView loginRegisterView = new LoginRegisterView();
        loginRegisterView.start(primaryStage);

    }

    public static void main(String[] args) {
        launch(args);
    }
}