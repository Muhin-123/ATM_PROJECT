package Atm_project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        System.out.println("🏧 Welcome to ATM");

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        // LOGIN VALIDATION
        if (!dao.login(accNo, pin)) {
            System.out.println("❌ Incorrect PIN! Access Denied.");
            System.exit(0);
        }

        System.out.println("✅ Login Successful!\n");

        while (true) {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");

      
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

            case 1:  // Balance
                dao.checkBalance(accNo);
                break;

            case 2:  // Deposit
                System.out.print("Enter PIN again: ");
                int pinVerify1 = sc.nextInt();

                if (dao.verifyPin(accNo, pinVerify1)) {
                    System.out.print("Enter Amount to Deposit: ");
                    double amt = sc.nextDouble();
                    dao.deposit(accNo, amt);
                } else {
                    System.out.println("❌ Wrong PIN. Transaction cancelled.");
                }
                break;

            case 3:  // Withdraw
                System.out.print("Enter PIN again: ");
                int pinVerify2 = sc.nextInt();

                if (dao.verifyPin(accNo, pinVerify2)) {
                    System.out.print("Enter Amount to Withdraw: ");
                    double amt2 = sc.nextDouble();
                    dao.withdraw(accNo, amt2);
                } else {
                    System.out.println("❌ Wrong PIN. Transaction cancelled.");
                }
                break;

            case 4:  // Change PIN
                System.out.print("Enter Old PIN: ");
                int oldPin = sc.nextInt();
                System.out.print("Enter New PIN: ");
                int newPin = sc.nextInt();

                dao.changePin(accNo, oldPin, newPin);
                break;

            case 5:
                System.out.println("👋 Thank you for using ATM!");
                System.exit(0);

            default:
                System.out.println("❌ Invalid Option!");
        }

        }
    }
}
