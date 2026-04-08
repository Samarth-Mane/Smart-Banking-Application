import java.sql.*;

public class AccountDetails{

    // database connection datails:
    static final String url = "jdbc:mysql://localhost:3306/banking_application";
    static final String user = "root";
    static final String password = "Samarth@2004";

    public void showAccountDetails(long accountNumber) {
        try{
        Connection con = DriverManager.getConnection(url,user,password);



        PreparedStatement ps = con.prepareStatement(
                "Select * from create_new_account where acc_no = ?"
        );
        ps.setLong(1,accountNumber);

        ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("-----------------------------------------------------");
                System.out.println("                   Account Details                   ");
                System.out.println("                                                     ");
                System.out.println("Account Number : " + rs.getLong("acc_no"));
                System.out.println("Name           : " + rs.getString("name"));
                System.out.println("Phone Number   : " + rs.getString("phoneNumber"));
                System.out.println("Pin Number     : " + rs.getInt("pin"));
                System.out.println("Balance        : " + rs.getDouble("balance"));
                System.out.println("                                                      ");
                System.out.println("------------------------------------------------------");


            }
            else {
                System.out.println("❌ Account not found");
            }

            con.close();


        }catch (Exception e){
            e.getStackTrace();
        }
}

    public static void main(String[] args) throws SQLException {
        Credit_Debit creditDebit = new Credit_Debit();


    }


}
