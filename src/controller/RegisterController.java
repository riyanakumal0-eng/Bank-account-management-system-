package controller;

import database.DBConnection;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterController {

    public boolean register(String username, String password, String role) {
        // --- Validation ---
        if (username == null || username.trim().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Error", "Username cannot be empty!");
            return false;
        }

        if (password == null || password.length() < 8) {
            showAlert(Alert.AlertType.ERROR, "Error", "Password must be at least 8 characters!");
            return false;
        }

        if (role == null || role.trim().isEmpty()) role = "User";

        String insertUserSql = "INSERT INTO users(username, password, role) VALUES (?, ?, ?)";
        String insertAccountSql = "INSERT INTO accounts(username, balance) VALUES (?, 0.00)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psUser = conn.prepareStatement(insertUserSql);
             PreparedStatement psAccount = conn.prepareStatement(insertAccountSql)) {

            conn.setAutoCommit(false);

            psUser.setString(1, username);
            psUser.setString(2, password);
            psUser.setString(3, role);
            int usersInserted = psUser.executeUpdate();

            psAccount.setString(1, username);
            int accountsInserted = psAccount.executeUpdate();

            if (usersInserted != 1 || accountsInserted != 1) {
                conn.rollback();
                showAlert(Alert.AlertType.ERROR, "Error", "Registration failed! Please try again.");
                return false;
            }

            conn.commit();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Registered Successfully!");
            System.out.println("RegisterController: registered username=" + username + " role=" + role);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Registration failed due to database error!");
            return false;
        }
    }

    // --- Utility method to show alert ---
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}