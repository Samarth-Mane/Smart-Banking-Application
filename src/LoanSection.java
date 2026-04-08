import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LoanSection {
    // database connection datails:
    static final String url = "jdbc:mysql://localhost:3306/banking_application";
    static final String user = "root";
    static final String password = "Samarth@2004";
    Scanner sc = new Scanner(System.in);

    public void loan_Section() {
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Hii Welcome to the loan section");

            System.out.println("Welcome to the Loan Section");
            System.out.println("Check the below and press the required Option:");
            int loanOptions;
            do{
                System.out.println("\n-----------Loan Section Menu---------------");
                System.out.println("1. Create a new Loan Application");
                System.out.println("2. Sign-in Existing Loan application");
                System.out.println("3. Exit...");

                System.out.println("Enter the Choice:");
                loanOptions = sc.nextInt();

                switch (loanOptions){
                    case 1:
                        System.out.println("Welcome to the Loan Creation section:");
                        int loancreate;
                        System.out.println("Enter the below required type of the loan:");
                        do{
                            System.out.println("------Loan Menu-------");
                            System.out.println("1. Home Loan");
                            System.out.println("2. Personal Loan");
                            System.out.println("3. Vehicle Loan");
                            System.out.println("4. Educational Loan");
                            System.out.println("5. Agricultural loan");
                            System.out.println("6. Gold Loan");
                            System.out.println("7. Exit");
                            loancreate = sc.nextInt();
                            String loanType = " ";
                            switch (loancreate){
                                case 1: loanType = "Home Loan"; break;
                                case 2: loanType = "Personal Loan"; break;
                                case 3: loanType = "Vehicle Loan"; break;
                                case 4: loanType = "Educational Loan"; break;
                                case 5: loanType = "Agricultural Loan"; break;
                                case 6: loanType = "Gold Loan"; break;
                            }
                            System.out.println("\n---"+loanType+" Application---");
                            //User Input---
                            System.out.print("Enter Account Number: ");
                            long accountNumber = sc.nextLong();

                            System.out.print("Enter Name: ");
                            String name = sc.next();

                            System.out.print("Enter Loan Amount: ");
                            double amount = sc.nextDouble();

                            System.out.print("Enter Duration (years): ");
                            int duration = sc.nextInt();

                            double principal = amount;
                            double annualRate = 12.0; // default
                            double monthlyRate = annualRate / (12 * 100);
                            int months = duration * 12;

                            double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, months)) /
                                    (Math.pow(1 + monthlyRate, months) - 1);

                            PreparedStatement ps = con.prepareStatement(
                                    "insert into loanSection (acc_no, name, loan_type, loan_amount, duration, loan_status,emi) VALUES (?, ?, ?, ?, ?, ?, ?)" // here the rate of interst is given by the bank which are by default 12%;
                            );
                            ps.setLong(1,accountNumber);
                            ps.setString(2,name);
                            ps.setString(3,loanType);
                            ps.setDouble(4,amount);
                            ps.setInt(5,duration);
                            ps.setString(6, "Pending");
                            ps.setDouble(7, emi);  //storing EMI


                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println("Loan Application Submitted Successfully!");
                            } else {
                                System.out.println("Failed to Apply for Loan");
                            }

                        }while (loancreate !=7);
                        System.out.println("Exiting...");
                        break;

                    case 2:
                        System.out.println("Welcome to your loan section");
                        System.out.println("Enter your Account number");
                        long accountNumber = sc.nextLong();

                        PreparedStatement ps = con.prepareStatement(
                                "select * from loanSection where acc_no = ?"
                        );
                        ps.setLong(1,accountNumber);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Loan Details Found");
                            System.out.println("------------------------------------------------------------");
                            System.out.println("                        Loan Details                        ");
                            System.out.println("                                                            ");
                            System.out.println("Account Number  : " + rs.getLong("acc_no"));
                            System.out.println("Loan Amount     : " + rs.getDouble("loan_amount"));
                            System.out.println("Loan Type       : " + rs.getString("loan_type"));
                            System.out.println("Loan Status     : " + rs.getString("loan_status"));
                            System.out.println("Duration        : " + rs.getInt("duration")+"Years");
                            System.out.println("EMI             : " +rs.getDouble("emi"));
                            System.out.println("------------------------------------------------------------");
                        }else{
                            System.out.println("No Details about this account is found!!");
                        }
                        break;
                    case 3:
                        System.out.println("Exiting ...");
                        break;
                    default:
                        System.out.println("Enter a valid choice!");
                        break;
                }
            }while (loanOptions!=3);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
