package models;

public class JointAccount extends Account {
    public JointAccount() {
        super("Joint");
    }
        @Override
    public double minimumDeposit() {
        return 150000;
    }
}

