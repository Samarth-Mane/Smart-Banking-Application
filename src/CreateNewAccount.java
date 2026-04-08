import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class CreateNewAccount {

    // database connection datails:
    static final String url = "jdbc:mysql://localhost:3306/banking_application";
    static final String user = "root";
    static final String password = "Samarth@2004";

    public void createAccount() {   // we give the METHOD instead of main because we want to return to this page if the user is new user while login.

        Scanner sc = new Scanner(System.in);

        try {
            // if the connection is successfull then the user input:
            // ------------------------------------------------------
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Enter user name:");
            String name = sc.next();

            System.out.println("Enter phone number:");
            String phoneNumber = sc.next();

            //phone number validation:
            if (!phoneNumber.matches("^[6-9][0-9]{9}$")) {  // the phone number should be always in the string only for the regular expression validation
                System.out.println("Invalid Number");
                return;
            }

            System.out.println("Generate a 4 digit unique pin:");
            int pin = sc.nextInt();

            System.out.println("Enter amount to deposit:");
            double balance = sc.nextDouble();

            long accountNumber;
            boolean exists; // it execute when the account number is already generated

            do {
                // account number generation -
                accountNumber = (long)(Math.random() * 10000000L) * 1000 + 111;

                String checkQuery = "SELECT acc_no FROM create_new_account WHERE acc_no=?";  // here the ? it is the user input
                PreparedStatement checkStmt = con.prepareStatement(checkQuery);  //PreparedStatement is a special Java object used to execute SQL queries safely and efficiently.
                checkStmt.setLong(1, accountNumber);//add the account number at the first index of the table

                ResultSet rs = checkStmt.executeQuery(); // it is used for the fetching of the data from the table. which use the query as the input parameter.
                exists = rs.next(); //then if the account number is generated then it is added to the database and it is set to true.

            } while (exists);

            // insertion of the data into the SQL
            String insertQuery = "INSERT INTO create_new_account(acc_no, name, phoneNumber, pin, balance) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery); // it will be connecting with the mysql and insert the data into it
            ps.setLong(1, accountNumber);
            ps.setString(2, name);
            ps.setString(3, phoneNumber);
            ps.setInt(4, pin);
            ps.setDouble(5, (balance + 600));

            int rows = ps.executeUpdate();

            /*
            * What executeUpdate() Does
            👉 executeUpdate() is used for:
            INSERT
            UPDATE
            DELETE
            👉 It returns an integer → number of rows affected in the database*/


            /*
            * ✅ Case 1: INSERT Successful
            rows = 1
            👉 One row inserted

            ❌ Case 2: INSERT Failed
            rows = 0
            👉 No row inserted

            🔄 Case 3: UPDATE Multiple Rows
            rows = 3
            👉 3 records updated

            ✅ Meaning of This Condition
            if (rows > 0)
            👉 Means:
            “At least one row was successfully affected”
            */


            //output
            if (rows > 0) {
                System.out.println("\n Account Created Successfully!");
                System.out.println("Your Account Number: " + accountNumber);
            } else {
                System.out.println(" Account Creation Failed");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}