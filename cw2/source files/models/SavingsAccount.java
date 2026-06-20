package models;

public class SavingsAccount extends Account {
    public SavingsAccount() {
        super("Savings");
    }
      @Override
    public double minimumDeposit() {
        return 50000; // example minimum deposit in UGX
    }
}

