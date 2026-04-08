import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login_Signup {

    // database connection datails:
    static final String url = "jdbc:mysql://localhost:3306/banking_application";
    static final String user = "root";
    static final String password = "Samarth@2004";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int attempt = 0;

        try {

            Connection con = DriverManager.getConnection(url,user,password);

            while (attempt < 3) {
                //--------------------User Input---------------
                System.out.println("Enter your account number");
                long accountNumber = sc.nextLong();

                System.out.println("Enter your valid Pin Number:");
                int pin = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                        "select * from create_new_account where acc_no = ? and pin = ?"
                );

                ps.setLong(1, accountNumber);
                ps.setInt(2, pin);

                ResultSet resultSet = ps.executeQuery();

                if (resultSet.next()) {
                    System.out.println("Login Successful");

                    System.out.println("Welcome to the Bank Your Account details are as follows:");
                    System.out.println("Please keep the details confidential no one should be able to access them please.");

                    AccountDetails ad = new AccountDetails();
                    ad.showAccountDetails(accountNumber);   // pass accNo if needed
                    break;
                } else {
                    // 🔹 Check if account exists (ONLY acc_no)
                    PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM create_new_account WHERE acc_no=?"
                    );

                    ps2.setLong(1, accountNumber);   // correct index

                    ResultSet rs2 = ps2.executeQuery();

                    if (rs2.next()) {
                        attempt++;
                        System.out.println("Wrong Password");   //if the account exists but pin wrong
                        if(attempt<3)
                            System.out.println("Re - Attempt you have " + (3 - attempt) + " Attempts only");
                    } else {
                        System.out.println("Wrong Account Details!");
                        System.out.println("New User - Create Account");

                        CreateNewAccount ca = new CreateNewAccount();
                        ca.createAccount();   //go to create account
                        break;
                    }
                }
            }
            if (attempt == 3) {
                System.out.println("❌ Account Locked. Too many attempts. Try after some time!!");
            }
            con.close();

        }catch (Exception e){
            e.getStackTrace();
        }
    }
}
