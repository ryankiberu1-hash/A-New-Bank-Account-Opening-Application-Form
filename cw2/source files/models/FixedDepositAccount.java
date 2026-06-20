package models;

public class FixedDepositAccount extends Account {
    public FixedDepositAccount() {
        super("Fixed Deposit");
    }
        

    @Override
    public double minimumDeposit() {
        return 200000;
    }
    
}
