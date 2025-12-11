package Atm_project;

public class Account {
    int accNo;
    String holderName;
    double balance;
    int pin;

    public Account(int accNo, String holderName, double balance, int pin) {
        this.accNo = accNo;
        this.holderName = holderName;
        this.balance = balance;
        this.pin = pin;
    }
}
