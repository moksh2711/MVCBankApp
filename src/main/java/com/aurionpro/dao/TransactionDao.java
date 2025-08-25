package com.aurionpro.dao;

import com.aurionpro.model.Transaction;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao {
    private DataSource dataSource;

    public TransactionDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean deposit(int userId, double amount) {
        String sql = "INSERT INTO transactions (from_user_id, to_user_id, amount, txn_type) VALUES (?, ?, ?, 'deposit')";
        return execute(sql, userId, userId, amount);
    }

    public boolean withdraw(int userId, double amount) {
        String sql = "INSERT INTO transactions (from_user_id, to_user_id, amount, txn_type) VALUES (?, ?, ?, 'withdrawal')";
        return execute(sql, userId, userId, amount);
    }

    public boolean transfer(int fromUserId, int toUserId, double amount) {
        String sql = "INSERT INTO transactions (from_user_id, to_user_id, amount, txn_type) VALUES (?, ?, ?, 'transfer')";
        return execute(sql, fromUserId, toUserId, amount);
    }

    private boolean execute(String sql, int fromId, int toId, double amount) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, fromId);
            stmt.setInt(2, toId);
            stmt.setDouble(3, amount);

            return stmt.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Transaction> getTransactionsByUserId(int userId) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE from_user_id = ? OR to_user_id = ? ORDER BY date_time DESC";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, userId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Transaction txn = new Transaction();
                txn.setId(rs.getInt("id"));
                txn.setFromUserId(rs.getInt("from_user_id"));
                txn.setToUserId(rs.getInt("to_user_id"));
                txn.setAmount(rs.getDouble("amount"));
                txn.setTxnType(rs.getString("txn_type"));
                txn.setDateTime(rs.getTimestamp("date_time"));

                list.add(txn);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public double getBalance(int userId) {
        double balance = 0;
        String sql = "SELECT txn_type, amount, from_user_id, to_user_id FROM transactions WHERE from_user_id = ? OR to_user_id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, userId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String type = rs.getString("txn_type");
                double amount = rs.getDouble("amount");
                int fromId = rs.getInt("from_user_id");
                int toId = rs.getInt("to_user_id");

                switch (type) {
                    case "deposit":
                        balance += amount;
                        break;
                    case "withdrawal":
                        balance -= amount;
                        break;
                    case "transfer":
                        if (fromId == userId) balance -= amount;
                        if (toId == userId) balance += amount;
                        break;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return balance;
    }
    
    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT id, txn_type, from_user_id, to_user_id, amount, date_time FROM transactions ORDER BY date_time DESC";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Transaction txn = new Transaction();
                txn.setId(rs.getInt("id"));
                txn.setTxnType(rs.getString("txn_type"));
                txn.setFromUserId(rs.getInt("from_user_id"));
                txn.setToUserId(rs.getInt("to_user_id"));
                txn.setAmount(rs.getDouble("amount"));
                txn.setDateTime(rs.getTimestamp("date_time"));
                transactions.add(txn);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }
}
