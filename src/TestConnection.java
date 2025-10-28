import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        // ✅ Update with your actual database name, username, and password
        String url = "jdbc:mysql://localhost:3306/fods_db?useSSL=false&serverTimezone=UTC";
        String user = "root";           // change if needed
        String password = "your_password"; // replace with your actual MySQL password

        try {
            // ✅ Explicitly load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully!");

            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connection successful!");
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ SQL Exception:");
            e.printStackTrace();
        }
    }
}
