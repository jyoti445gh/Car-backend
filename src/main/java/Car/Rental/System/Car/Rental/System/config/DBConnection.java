package Car.Rental.System.Car.Rental.System.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/carsystem";
    private static final String USER = "root";
    private static final String PASSWORD = "jyoti";

    // store ONE connection
    private static Connection connection = null;

    public static synchronized Connection getConnection() throws Exception {

        // If connection already exists AND is not closed → return it
        if (connection != null && !connection.isClosed()) {
            return connection;
        }

        // Else create a new connection
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection(URL, USER, PASSWORD);
        return connection;
    }
}
