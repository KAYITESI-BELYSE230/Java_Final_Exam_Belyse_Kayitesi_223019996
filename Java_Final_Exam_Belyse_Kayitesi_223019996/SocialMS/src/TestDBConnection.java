import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDBConnection {

    public static void main(String[] args) {

        // Database credentials
        String url = "jdbc:mysql://localhost:3306/socialms"; // replace 'mydb' with your database name
        String dbUser = "root";                          // your DB username
        String dbPassword = "";                  // your DB password

        Connection conn = null;

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully!");

            // Attempt to connect to the database
            conn = DriverManager.getConnection(url, dbUser, dbPassword);

            if (conn != null) {
                System.out.println("Database connection successful!");
            } else {
                System.out.println("Failed to make connection!");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed! Check database URL, username, or password.");
            e.printStackTrace();
        } finally {
            // Close the connection if it was opened
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
