//package src;
import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/food_donation_system";
    private static final String USER = "root";
    private static final String PASSWORD = "AVNI";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("⚠️ Database Connection Failed: " + e.getMessage());
            return null;
        }
    }
}
