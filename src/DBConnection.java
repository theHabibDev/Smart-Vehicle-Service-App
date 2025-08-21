import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    //Class.forName("com.mysql.cj.jdbc.Driver");

    private static final String URL = "jdbc:mysql://localhost:3306/oopproject";
    private static final String USER = "root";
    private static final String PASSWORD = "habib968";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}