package controller;

import database.DBConnection;
import java.sql.*;

public class LoginController {

    public String login(String username, String password) {
        String query = "SELECT role FROM users WHERE username=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("role"); // User or Admin

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}