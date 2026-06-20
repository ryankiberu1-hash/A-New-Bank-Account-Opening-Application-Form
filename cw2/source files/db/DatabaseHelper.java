package db;

import java.sql.*;
import java.time.Year;
import java.util.HashMap;
import java.util.Map;

public class DatabaseHelper {
    private static final String URL = "jdbc:ucanaccess://Accounts.accdb";
    private static Map<String, Integer> counters = new HashMap<>();

    // Generate account number: BRANCHCODE-YYYY-xxxxxx
    public static String generateAccountNumber(String branch) {
        String branchCode = switch (branch) {
            case "Kampala" -> "KLA";
            case "Gulu" -> "GUL";
            case "Mbarara" -> "MBA";
            case "Jinja" -> "JIN";
            case "Mbale" -> "MBL";
            default -> "UNK";
        };

        int year = Year.now().getValue();
        String key = branchCode + "-" + year;
        counters.putIfAbsent(key, 0);
        counters.put(key, counters.get(key) + 1);

        return branchCode + "-" + year + "-" + String.format("%06d", counters.get(key));
    }

    // Save account record into MS Access
    public static void saveAccount(String accNo, String firstName, String lastName, String nin,
                                   String email, String phone, String dob,
                                   String branch, String type, int deposit) {
        try (Connection conn = DriverManager.getConnection(URL)) {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Accounts (AccountNo, FirstName, LastName, NIN, Email, Phone, DOB, Branch, AccountType, Deposit) VALUES (?,?,?,?,?,?,?,?,?,?)"
            );
            ps.setString(1, accNo);
            ps.setString(2, firstName);
            ps.setString(3, lastName);
            ps.setString(4, nin);
            ps.setString(5, email);
            ps.setString(6, phone);
            ps.setString(7, dob);
            ps.setString(8, branch);
            ps.setString(9, type);
            ps.setInt(10, deposit);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
