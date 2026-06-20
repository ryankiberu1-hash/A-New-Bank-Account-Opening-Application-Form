package models;

public class AccountFactory {
    public static Account create(String type, int deposit) {
        switch (type) {
            case "Savings": return new SavingsAccount();
            case "Current": return new CurrentAccount();
            case "Fixed Deposit": return new FixedDepositAccount();
            case "Student": return new StudentAccount();
            case "Joint": return new JointAccount();
            default: throw new IllegalArgumentException("Unknown account type");
        }
    }
}

