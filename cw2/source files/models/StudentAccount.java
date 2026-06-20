package models;

public class StudentAccount extends Account {
    public StudentAccount() {
        super("Student");
    }

    @Override
    public double minimumDeposit() {
        return 20000;
    }
}
