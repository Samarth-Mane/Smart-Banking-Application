import java.sql.*;

public class Main {
    private static String url;

    public static void main(String[] args) throws SQLException {


        /*here are the 7 steps of connecting the java to the db
         * 1. Import the package
         * 2. load and regester (optional)
         * 3. create connection
         * 4. create a statment
         * 5. execute the statment
         * 6. process the result
         * 7. close
         * */



        // this below program check weather the intelijj is connected to the db or not

        // Database URL
        String url = "jdbc:mysql://localhost:3306/banking_application";

        // Database credentials
        String username = "root";
        String password = "Samarth@2004";
        String query = " ";// here we will be writing the mysql query which should be present in the sql


//        Connection con = DriverManager .getConnection(url,username,password); // step 3 creating a connection
//        System.out.println("Connection through the connection is establieshed");

        Connection con = DriverManager .getConnection(url,username,password);
        Statement st = con.createStatement(); // it is a by default interface this is step 4

        // step 5 execute the statment -
//        st.execute();// we use this if we want to change some data in the table wrt to select query
            ResultSet rs = st.executeQuery(query); // it is used for the fetching of the data from the table. which use the query as the input parameter.
            // so basically were we have to store the returned result from the query from the sql it is in the ResultSet with its object creation.
//        System.out.println(rs.next()); // it basically return true or false based on the next line if their is next line then it return true else false.

            // above we just get the boolean true or false but when we want the accurate value then we use the
        String name = rs.getString("columnName"); // so basically it gives the data of the particular column name present their. or just specify the number like 1,2,3 which indicates the column index
        System.out.println(name);


        // Establish the connection
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            System.out.println("Connected to the database.");
            System.out.println(connection); // if the establishment is done then on which connection id it is connected.

            // Perform database operations here

        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
        con.close(); // last step it is compulsory to close the connection

        // crud operations on the jdbc


    }

}












