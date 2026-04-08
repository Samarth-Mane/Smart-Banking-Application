import java.sql.*;
import java.util.Scanner;

public class AccountStatments {

    static final String url = "jdbc:mysql://localhost:3306/banking_application";
    static final String user = "root";
    static final String password = "Samarth@2004";

    Scanner sc = new Scanner(System.in);

    public void printStatement() {

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Account Number: ");
            long accountNumber = sc.nextLong();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT txn_id, txn_type, amount, balance_after, txn_date " +
                            "FROM transactions WHERE acc_no = ? ORDER BY txn_date DESC"
            );

            ps.setLong(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===================== ACCOUNT STATEMENT =====================");
            System.out.printf("%-10s %-12s %-12s %-15s %-20s\n",
                    "Txn ID", "Type", "Amount", "Balance", "Date & Time");
            System.out.println("---------------------------------------------------------------");

            boolean found = false;

            while (rs.next()) {
                found = true;

                int txnId = rs.getInt("txn_id");
                String type = rs.getString("txn_type");
                double amount = rs.getDouble("amount");
                double balance = rs.getDouble("balance_after");
                Timestamp date = rs.getTimestamp("txn_date");

                System.out.printf("%-10d %-12s %-12.2f %-15.2f %-20s\n",
                        txnId, type, amount, balance, date);
            }

            if (!found) {
                System.out.println("No transactions found!");
            }

            System.out.println("===================================================");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}