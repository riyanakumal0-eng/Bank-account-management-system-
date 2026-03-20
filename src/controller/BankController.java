package controller;

import database.DBConnection;
import model.TransactionRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BankController {

    public boolean deposit(String username, double amount) {
        if (amount <= 0) return false;

        String updateSql = "UPDATE accounts SET balance = balance + ? WHERE username = ?";
        String insertTxSql = "INSERT INTO transactions(username,type,amount) VALUES (?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psUpdate = conn.prepareStatement(updateSql);
             PreparedStatement psTx = conn.prepareStatement(insertTxSql)) {

            conn.setAutoCommit(false);

            psUpdate.setDouble(1, amount);
            psUpdate.setString(2, username);
            int updated = psUpdate.executeUpdate();

            if (updated == 0) {
                conn.rollback();
                return false;
            }

            psTx.setString(1, username);
            psTx.setString(2, "Deposit");
            psTx.setDouble(3, amount);
            psTx.executeUpdate();

            conn.commit();
            System.out.println("BankController: deposit ok username=" + username + " amount=" + amount);
            return true;
        } catch (Exception e) {
            System.err.println("BankController: deposit failed username=" + username + " amount=" + amount);
            e.printStackTrace();
            return false;
        }
    }

    public boolean withdraw(String username, double amount) {
        if (amount <= 0) return false;

        String checkSql = "SELECT balance FROM accounts WHERE username = ? FOR UPDATE";
        String updateSql = "UPDATE accounts SET balance = balance - ? WHERE username = ?";
        String insertTxSql = "INSERT INTO transactions(username,type,amount) VALUES (?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psCheck = conn.prepareStatement(checkSql);
             PreparedStatement psUpdate = conn.prepareStatement(updateSql);
             PreparedStatement psTx = conn.prepareStatement(insertTxSql)) {

            conn.setAutoCommit(false);

            psCheck.setString(1, username);
            ResultSet rs = psCheck.executeQuery();

            if (!rs.next()) {
                conn.rollback();
                return false;
            }

            double balance = rs.getDouble("balance");
            if (balance < amount) {
                conn.rollback();
                return false;
            }

            psUpdate.setDouble(1, amount);
            psUpdate.setString(2, username);
            int updated = psUpdate.executeUpdate();

            if (updated == 0) {
                conn.rollback();
                return false;
            }

            psTx.setString(1, username);
            psTx.setString(2, "Withdraw");
            psTx.setDouble(3, amount);
            psTx.executeUpdate();

            conn.commit();
            System.out.println("BankController: withdraw ok username=" + username + " amount=" + amount);
            return true;
        } catch (Exception e) {
            System.err.println("BankController: withdraw failed username=" + username + " amount=" + amount);
            e.printStackTrace();
            return false;
        }
    }

    public double getBalance(String username) {
        String sql = "SELECT balance FROM accounts WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("balance");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<TransactionRecord> getHistory(String username) {
        List<TransactionRecord> history = new ArrayList<>();

        String sql = "SELECT type, amount, `date` FROM transactions WHERE username = ? ORDER BY `date` DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                TransactionRecord tr = new TransactionRecord();
                tr.setType(rs.getString("type"));
                tr.setAmount(rs.getDouble("amount"));
                tr.setDate(rs.getString("date"));
                history.add(tr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return history;
    }
}