import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Credit_Debit {

    // database connection datails:
    static final String url = "jdbc:mysql://localhost:3306/banking_application";
    static final String user = "root";
    static final String password = "Samarth@2004";

    public static void main(String[] args) {
        // use switch statments to select among 2 credit and debit the amount
//        do {
//            System.out.println();
//        }while ();

        Scanner sc = new Scanner(System.in);
        //-- user input
        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Enter the Account Number:");
            long accountNumber = sc.nextLong();

            System.out.println("Enter the pin number:");
            int pin = sc.nextInt();

            System.out.println("Welcome to the Banking Application");
            System.out.println("Check the below and press the required Option:");

            int option;
            do {
                System.out.println("\n----- BANK MENU -----");
                System.out.println("1. Deposit Amount");
                System.out.println("2. Withdraw Money");
                System.out.println("3. Loan Related Queries");
                System.out.println("4. Print Account Details and Exit");
                System.out.println("5. Transaction History:");
                System.out.println("-------------------------");

                System.out.print("Enter your choice: ");
                option = sc.nextInt();

                double amount;

                switch (option) {
                    case 1:
                        System.out.println("💰 Deposit Selected");
                        System.out.print("Enter amount to deposit: ");
                        amount = sc.nextDouble();

                        // 1. Update balance
                        PreparedStatement ps = con.prepareStatement(
                                "UPDATE create_new_account SET balance = balance + ? WHERE acc_no = ?"
                        );
                        ps.setDouble(1, amount);
                        ps.setLong(2, accountNumber);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {

                            // 2. Get updated balance
                            PreparedStatement getBal = con.prepareStatement(
                                    "SELECT balance FROM create_new_account WHERE acc_no = ?"
                            );
                            getBal.setLong(1, accountNumber);
                            ResultSet rs = getBal.executeQuery();

                            double updatedBalance = 0;
                            if (rs.next()) {
                                updatedBalance = rs.getDouble("balance");
                            }

                            // 3. Insert into transactions
                            PreparedStatement psTxn = con.prepareStatement(
                                    "INSERT INTO transactions (acc_no, txn_type, amount, balance_after) VALUES (?, ?, ?, ?)"
                            );
                            psTxn.setLong(1, accountNumber);
                            psTxn.setString(2, "Deposit");
                            psTxn.setDouble(3, amount);
                            psTxn.setDouble(4, updatedBalance);
                            psTxn.executeUpdate();

                            System.out.println("Amount Deposited Successfully!");
                        } else {
                            System.out.println("Deposit Failed");
                        }
                        break;

                    case 2:
                        System.out.println("Withdrawal Selected");
                        System.out.print("Enter amount to withdraw: ");
                        amount = sc.nextDouble();

                        // 1. Update balance
                        PreparedStatement ps1 = con.prepareStatement(
                                "UPDATE create_new_account SET balance = balance - ? WHERE acc_no = ? AND balance >= ?"
                        );
                        ps1.setDouble(1, amount);
                        ps1.setLong(2, accountNumber);
                        ps1.setDouble(3, amount);

                        int row1 = ps1.executeUpdate();

                        if (row1 > 0) {

                            // 2. Get updated balance
                            PreparedStatement getBal = con.prepareStatement(
                                    "SELECT balance FROM create_new_account WHERE acc_no = ?"
                            );
                            getBal.setLong(1, accountNumber);
                            ResultSet rs = getBal.executeQuery();

                            double updatedBalance = 0;
                            if (rs.next()) {
                                updatedBalance = rs.getDouble("balance");
                            }

                            // 3. Insert transaction
                            PreparedStatement psTxn = con.prepareStatement(
                                    "INSERT INTO transactions (acc_no, txn_type, amount, balance_after) VALUES (?, ?, ?, ?)"
                            );
                            psTxn.setLong(1, accountNumber);
                            psTxn.setString(2, "Withdraw");
                            psTxn.setDouble(3, amount);
                            psTxn.setDouble(4, updatedBalance);
                            psTxn.executeUpdate();

                            System.out.println("Withdrawal Successful!");
                        } else {
                            System.out.println("Insufficient Balance");
                        }
                        break;

                    case 3:
                        System.out.println("Redirecting you to the Loan Section!!");
                        LoanSection loan = new LoanSection();
                        loan.loan_Section();
                        break;

                    case 4:
                        System.out.println("Printing The Account Statments:");
                        System.out.println("Here is your Account Details please view it properly if any query reach no your nearest bank");
                        AccountDetails ad = new AccountDetails();
                        ad.showAccountDetails(accountNumber);
                        System.out.println("\nExiting... Thank you!");
                        break;

                    case 5:
                        System.out.println("Transaction History:");
                        AccountStatments accountStatments = new AccountStatments();
                        accountStatments.printStatement();


                    default:
                        System.out.println(" Invalid option. Try again.");
                }

            } while (option != 5);   //loop until user selects exit
            con.close();
        }catch (Exception e){
            e.getStackTrace();
        }
    }
}
