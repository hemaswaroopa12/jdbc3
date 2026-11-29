import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/employee_db1";
        String username = "root";
        String password = "roopa333";

        return DriverManager.getConnection(url, username, password);
    }
}