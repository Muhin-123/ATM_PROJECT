package Atm_project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    // ------------------------ LOGIN USING PIN ------------------------
    public boolean login(int accNo, int pin) {
        try (Connection con = DBconnect.getConnection()) {

            String sql = "SELECT * FROM accounts WHERE acc_no=? AND pin=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);
            ps.setInt(2, pin);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // TRUE = login success
        }
        catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean verifyPin(int accNo, int pin) {
        try (Connection con = DBconnect.getConnection()) {
            String sql = "SELECT * FROM accounts WHERE acc_no=? AND pin=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);
            ps.setInt(2, pin);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    // ------------------------ CHECK BALANCE ------------------------
    public void checkBalance(int accNo) {
        try (Connection con = DBconnect.getConnection()) {

            String sql = "SELECT holder_name, balance FROM accounts WHERE acc_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Account Holder: " + rs.getString("holder_name"));
                System.out.println("Current Balance: ₹" + rs.getDouble("balance"));
            } else {
                System.out.println("❌ Account Not Found!");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    // ------------------------ DEPOSIT MONEY ------------------------
    public void deposit(int accNo, double amount) {
        try (Connection con = DBconnect.getConnection()) {

            String sql = "UPDATE accounts SET balance = balance + ? WHERE acc_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accNo);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("💰 Amount Deposited Successfully!");
            else
                System.out.println("❌ Account Not Found!");

        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    // ------------------------ WITHDRAW MONEY ------------------------
    public void withdraw(int accNo, double amount) {
        try (Connection con = DBconnect.getConnection()) {

            // Step 1: Check current balance
            String checkSql = "SELECT balance FROM accounts WHERE acc_no=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setInt(1, accNo);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");

                if (currentBalance >= amount) {

                    // Step 2: Withdraw
                    String sql = "UPDATE accounts SET balance = balance - ? WHERE acc_no=?";
                    PreparedStatement ps2 = con.prepareStatement(sql);
                    ps2.setDouble(1, amount);
                    ps2.setInt(2, accNo);
                    ps2.executeUpdate();

                    System.out.println("🏧 Withdrawal Successful!");
                }
                else {
                    System.out.println("❌ Insufficient Balance!");
                }
            }
            else {
                System.out.println("❌ Account Not Found!");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
 // ------------------------ CHANGE PIN ------------------------
    public void changePin(int accNo, int oldPin, int newPin) {
        try (Connection con = DBconnect.getConnection()) {

            // Step 1: Check old PIN
            String checkSql = "SELECT pin FROM accounts WHERE acc_no=? AND pin=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setInt(1, accNo);
            ps1.setInt(2, oldPin);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                // Step 2: Update with new PIN
                String updateSql = "UPDATE accounts SET pin=? WHERE acc_no=?";
                PreparedStatement ps2 = con.prepareStatement(updateSql);

                ps2.setInt(1, newPin);
                ps2.setInt(2, accNo);

                ps2.executeUpdate();

                System.out.println("🔐 PIN changed successfully!");

            } else {
                System.out.println("❌ Incorrect old PIN!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
