package accounts;

import users.User;

public class UserAccount {
    private long accountNumber;
    private double balance;


    public UserAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void Deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount Deposited : " + amount);
    }
    public void Withdraw(double amount) {
        if(amount > balance) {
            System.out.println("Cannot Withdraw the amount. Insufficient Balance.");
        }
        else {
            balance = balance - amount;
            System.out.println("Amount Withdrawn : " + amount);
        }
    }
    public void displayAccountDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance : " + balance);
    }
}
