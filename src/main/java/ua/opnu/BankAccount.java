package ua.opnu;

public class BankAccount {
    String name;
    double balance;
    double transactionFee;

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.transactionFee = 0.0;
    }

    public void setTransactionFee(double fee) {
        this.transactionFee = fee;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public double getBalance() {
        return this.balance;
    }

    public boolean withdraw(double amount) {
        if (amount + transactionFee <= balance && amount > 0) {
            balance -= amount + transactionFee;
            return true;
        }
        return false;
    }

    public boolean transfer(BankAccount receiver, double amount) {
        if (this.withdraw(amount)) {
            receiver.deposit(amount);
            return true;
        }
        return false;
    }
}
