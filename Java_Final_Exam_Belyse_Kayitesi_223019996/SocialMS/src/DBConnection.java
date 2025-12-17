import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Update these to match your WAMP MySQL config
    private static final String URL = "jdbc:mysql://localhost:3306/SocialMS";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // default WAMP root password is empty

    // Get a connection (throws SQLException to caller)
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
