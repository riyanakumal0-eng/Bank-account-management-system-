package view;

import controller.LoginController;
import controller.RegisterController;
import controller.BankController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginRegisterView {

    public void start(Stage stage) {

        LoginController lc = new LoginController();
        RegisterController rc = new RegisterController();

        // ===== LEFT PANEL =====
        VBox leftPane = new VBox(20);
        leftPane.setAlignment(Pos.CENTER);
        leftPane.setPadding(new Insets(20));
        leftPane.setStyle("-fx-background-color: #5A4DAF;");

        Label titleLabel = new Label("Bank Account Management System");
        titleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");

        Label descLabel = new Label("Manage your Bank efficiently");
        descLabel.setStyle("-fx-text-fill: white;");

        leftPane.getChildren().addAll(titleLabel, descLabel);

        // ===== RIGHT PANEL =====
        VBox rightPane = new VBox(15);
        rightPane.setAlignment(Pos.TOP_CENTER);
        rightPane.setPadding(new Insets(30));
        rightPane.setStyle("-fx-background-color: white;");

        // ===== TOGGLE =====
        ToggleGroup toggle = new ToggleGroup();
        RadioButton loginToggle = new RadioButton("Login");
        RadioButton registerToggle = new RadioButton("Register ");

        loginToggle.setToggleGroup(toggle);
        registerToggle.setToggleGroup(toggle);
        loginToggle.setSelected(true);

        HBox toggleBox = new HBox(15, loginToggle, registerToggle);
        toggleBox.setAlignment(Pos.CENTER);

        // ===== MESSAGE =====
        Label messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: red;");

        // ===== LOGIN FORM =====
        VBox loginForm = new VBox(10);
        loginForm.setAlignment(Pos.CENTER);

        TextField loginUser = new TextField();
        loginUser.setPromptText("Username");

        PasswordField loginPass = new PasswordField();
        loginPass.setPromptText("Password");

        Button loginBtn = new Button("Login");

        loginBtn.setOnAction(e -> {

        	 String username = loginUser.getText();
        	    String password = loginPass.getText();

        	    if (username.isEmpty() || password.isEmpty()) {
        	        messageLabel.setText("Please fill all fields!");
        	        return;
        	    }

        	    String dbRole = lc.login(username, password);

        	    if (dbRole != null) {
        	        messageLabel.setText("Login Successful!");

	        // Pass username to dashboard so balance/deposit/withdraw work per account.
	       // DashBoardView dashboard = new DashBoardView(username);
        	      //  dashboard.start(stage);

        	    } else {
        	        messageLabel.setText("Invalid username or password");
        	    }
        });

        loginForm.getChildren().addAll(loginUser, loginPass, loginBtn);

        // ===== REGISTER FORM =====
        VBox registerForm = new VBox(10);
        registerForm.setAlignment(Pos.CENTER);

        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField regUser = new TextField();
        regUser.setPromptText("Username");

        PasswordField regPass = new PasswordField();
        regPass.setPromptText("Password");

        PasswordField confirmPass = new PasswordField();
        confirmPass.setPromptText("Confirm Password");

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("User", "Admin");
        roleBox.setValue("User"); 
        CheckBox terms = new CheckBox("I agree to the terms and conditions");

        Button regBtn = new Button("Register");

        regBtn.setOnAction(e -> {

            if (!regPass.getText().equals(confirmPass.getText())) {
                messageLabel.setText("Passwords do not match!");
                return;
            }

            if (!terms.isSelected()) {
                messageLabel.setText("Please agree to the terms before continuing.");
                return;
            }

            String selectedRole = roleBox.getValue();

            boolean registered = rc.register(regUser.getText(), regPass.getText(), selectedRole);
            if (registered) {
                // Confirm account is created in DB.
                double initialBalance = new BankController().getBalance(regUser.getText());
                messageLabel.setText("Registered successfully! Balance: " + initialBalance);
                DashBoardView dashboard = new DashBoardView(regUser.getText());
                dashboard.start(stage);
            } else {
                messageLabel.setText("Registration failed (username may already exist).");
            }
        });

        registerForm.getChildren().addAll(
                fullNameField, emailField, regUser,
                regPass, confirmPass, roleBox, terms, regBtn
        );

        // ===== STACK SWITCH =====
        StackPane formContainer = new StackPane();
        formContainer.getChildren().addAll(loginForm, registerForm);

        registerForm.setVisible(false);

        // ===== TOGGLE LOGIC =====
        loginToggle.setOnAction(e -> {
            loginForm.setVisible(true);
            registerForm.setVisible(false);
            messageLabel.setText("");
        });

        registerToggle.setOnAction(e -> {
            loginForm.setVisible(false);
            registerForm.setVisible(true);
            messageLabel.setText("");
        });

        // ===== ADD ALL =====
        rightPane.getChildren().addAll(toggleBox, formContainer, messageLabel);

        // ===== MAIN LAYOUT =====
        HBox mainLayout = new HBox(leftPane, rightPane);
        HBox.setHgrow(leftPane, Priority.ALWAYS);
        HBox.setHgrow(rightPane, Priority.ALWAYS);

        Scene scene = new Scene(mainLayout, 800, 400);
        
        stage.setScene(scene);
        stage.setTitle("Login / Register");
        stage.show();
    }
}