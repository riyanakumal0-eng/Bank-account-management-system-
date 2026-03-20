package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String MYSQL_PASSWORD = "123456789";

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/bank_system"
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

            return DriverManager.getConnection(url, "root", MYSQL_PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getMysqlPassword() {
        return MYSQL_PASSWORD;
    }
}