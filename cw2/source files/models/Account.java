package models;

public abstract class Account {
    protected String type;
    protected double balance;

    public Account(String type) {
        this.type = type;
        this.balance = 0.0;
    }

    public String getType() {
        return type;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    // Each subclass must implement this
    public abstract double minimumDeposit();
}


