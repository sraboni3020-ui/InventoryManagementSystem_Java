import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection connection = null;

        try {
            String url = "jdbc:mysql://localhost:3306/inventory_db";
            String username = "root";
            String password = "";

            connection = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return connection;
    }
}