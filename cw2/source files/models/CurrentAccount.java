package models;

public class CurrentAccount extends Account {
    public CurrentAccount() {
        super("Current");
    }
      @Override
    public double minimumDeposit() {
        return 100000;
    }
}

