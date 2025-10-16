package ua.opnu;

public class BankAccount {
    String name;
    double balance;
    double transactionFee = 0.0;

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void setTransactionFee(double fee) {
        this.transactionFee = fee;
    }

    public void deposit(double amount) {
        if (amount > 0)
            balance += amount;
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        double total = amount + transactionFee;
        if (total <= balance) {
            balance -= total;
            return true;
        }
        return false;
    }

    public boolean transfer(BankAccount receiver, double amount) {
        if (withdraw(amount)) {
            receiver.deposit(amount);
            return true;
        }
        return false;
    }
}
