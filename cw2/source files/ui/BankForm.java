package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import models.*;
import utils.Validation;
import db.DatabaseHelper;

import java.time.LocalDate;

public class BankForm extends Application {
    private TextField firstName, lastName, nin, email, confirmEmail, phone, pin, confirmPin, deposit;
    private ComboBox<Integer> yearBox, monthBox, dayBox;
    private ComboBox<String> accountTypeBox, branchBox;
    private TextArea summaryArea;

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);

        firstName = new TextField();
        lastName = new TextField();
        nin = new TextField();
        email = new TextField();
        confirmEmail = new TextField();
        phone = new TextField();
        pin = new TextField();
        confirmPin = new TextField();
        deposit = new TextField();

        yearBox = new ComboBox<>();
        monthBox = new ComboBox<>();
        dayBox = new ComboBox<>();
        for (int y = 1950; y <= LocalDate.now().getYear(); y++) yearBox.getItems().add(y);
        for (int m = 1; m <= 12; m++) monthBox.getItems().add(m);

        accountTypeBox = new ComboBox<>();
        accountTypeBox.getItems().addAll("Savings", "Current", "Fixed Deposit", "Student", "Joint");

        branchBox = new ComboBox<>();
        branchBox.getItems().addAll("Kampala", "Gulu", "Mbarara", "Jinja", "Mbale");

        summaryArea = new TextArea();
        summaryArea.setEditable(false);

        Button submitBtn = new Button("Submit");
        Button resetBtn = new Button("Reset");

        submitBtn.setOnAction(e -> handleSubmit());
        resetBtn.setOnAction(e -> clearForm());

        grid.add(new Label("First Name:"), 0, 0); grid.add(firstName, 1, 0);
        grid.add(new Label("Last Name:"), 0, 1); grid.add(lastName, 1, 1);
        grid.add(new Label("NIN:"), 0, 2); grid.add(nin, 1, 2);
        grid.add(new Label("Email:"), 0, 3); grid.add(email, 1, 3);
        grid.add(new Label("Confirm Email:"), 0, 4); grid.add(confirmEmail, 1, 4);
        grid.add(new Label("Phone:"), 0, 5); grid.add(phone, 1, 5);
        grid.add(new Label("PIN:"), 0, 6); grid.add(pin, 1, 6);
        grid.add(new Label("Confirm PIN:"), 0, 7); grid.add(confirmPin, 1, 7);
        grid.add(new Label("DOB:"), 0, 8); grid.add(yearBox, 1, 8); grid.add(monthBox, 2, 8); grid.add(dayBox, 3, 8);
        grid.add(new Label("Account Type:"), 0, 9); grid.add(accountTypeBox, 1, 9);
        grid.add(new Label("Branch:"), 0, 10); grid.add(branchBox, 1, 10);
        grid.add(new Label("Deposit:"), 0, 11); grid.add(deposit, 1, 11);
        grid.add(submitBtn, 0, 12); grid.add(resetBtn, 1, 12);
        grid.add(new Label("Account Summary:"), 0, 13); grid.add(summaryArea, 1, 13, 3, 1);

        stage.setScene(new Scene(grid, 600, 600));
        stage.setTitle("First Bank Uganda - Account Opening");
        stage.show();
    }

    private void handleSubmit() {
        String errors = Validation.validateForm(firstName.getText(), lastName.getText(), nin.getText(),
                email.getText(), confirmEmail.getText(), phone.getText(), pin.getText(), confirmPin.getText(),
                yearBox.getValue(), monthBox.getValue(), dayBox.getValue(),
                accountTypeBox.getValue(), branchBox.getValue(), deposit.getText());

        if (!errors.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR, errors);
            alert.showAndWait();
            return;
        }

        Account account = AccountFactory.create(accountTypeBox.getValue(), Integer.parseInt(deposit.getText()));
        String accNo = DatabaseHelper.generateAccountNumber(branchBox.getValue());
        String summary = accNo + " | " + firstName.getText() + " " + lastName.getText() + " | " +
                accountTypeBox.getValue() + " | " + branchBox.getValue() + " | " +
                "+256" + phone.getText().substring(4) + " | Deposit " + deposit.getText() + " | " + email.getText();

        summaryArea.setText(summary);
        DatabaseHelper.saveAccount(accNo, firstName.getText(), lastName.getText(), nin.getText(),
                email.getText(), phone.getText(), yearBox.getValue() + "-" + monthBox.getValue() + "-" + dayBox.getValue(),
                branchBox.getValue(), accountTypeBox.getValue(), Integer.parseInt(deposit.getText()));
    }

    private void clearForm() {
        firstName.clear(); lastName.clear(); nin.clear(); email.clear(); confirmEmail.clear();
        phone.clear(); pin.clear(); confirmPin.clear(); deposit.clear();
        yearBox.getSelectionModel().clearSelection(); monthBox.getSelectionModel().clearSelection(); dayBox.getSelectionModel().clearSelection();
        accountTypeBox.getSelectionModel().clearSelection(); branchBox.getSelectionModel().clearSelection();
        summaryArea.clear();
    }
}

