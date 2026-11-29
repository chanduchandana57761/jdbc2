package BankingSystem;

import java.sql.*;

public class BankAccountDAO {

    public void insertAccount(BankAccount b, String type) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, b.getAccountId());
            ps.setString(2, b.getCustomerName());
            ps.setString(3, type);
            ps.setDouble(4, b.getBalance());

            ps.executeUpdate();

            System.out.println("Account Created Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void searchAccount(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bank_accounts WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Account ID: " + rs.getInt("accountId"));
                System.out.println("Customer: " + rs.getString("customerName"));
                System.out.println("Account Type: " + rs.getString("accountType"));
                System.out.println("Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("Account Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deposit(int id, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Amount Deposited Successfully");
            } else {
                System.out.println("Account Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void withdraw(int id, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ? AND balance >= ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, id);
            ps.setDouble(3, amount);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Amount Withdrawn Successfully");
            } else {
                System.out.println("Insufficient Balance or Account Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
