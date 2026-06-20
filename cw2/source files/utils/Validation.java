package utils;

public class Validation {
    public static String validateForm(String firstName, String lastName, String nin,
                                      String email, String confirmEmail, String phone,
                                      String pin, String confirmPin,
                                      Integer year, Integer month, Integer day,
                                      String accountType, String branch, String deposit) {
        StringBuilder errors = new StringBuilder();

        if (firstName == null || firstName.length() < 2) errors.append("Invalid First Name\n");
        if (!nin.matches("[A-Z0-9]{14}")) errors.append("NIN must be 14 uppercase alphanumeric\n");
        if (!email.equals(confirmEmail)) errors.append("Emails do not match\n");
        if (!phone.matches("\\+256\\d{9}")) errors.append("Phone must be +256XXXXXXXXX\n");
        if (!pin.equals(confirmPin)) errors.append("PINs do not match\n");

        return errors.toString();
    }
}

