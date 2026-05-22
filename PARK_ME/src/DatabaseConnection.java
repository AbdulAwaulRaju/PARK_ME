import java.sql.*;
import javax.swing.JOptionPane;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "parking_lot_system";
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL + DB_NAME, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 Statement stmt = conn.createStatement()) {

                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
                stmt.executeUpdate("USE " + DB_NAME);

                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS slots (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        type VARCHAR(10) NOT NULL,
                        status VARCHAR(10) NOT NULL DEFAULT 'available'
                    );
                """);

                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS vehicles (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        license_plate VARCHAR(20) NOT NULL,
                        type VARCHAR(10) NOT NULL,
                        entry_time DATETIME NOT NULL,
                        exit_time DATETIME,
                        slot_id INT,
                        FOREIGN KEY (slot_id) REFERENCES slots(id)
                    );
                """);

                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS transactions (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        vehicle_id INT NOT NULL,
                        slot_id INT NOT NULL,
                        amount DECIMAL(10, 2) NOT NULL,
                        payment_time DATETIME NOT NULL,
                        FOREIGN KEY (vehicle_id) REFERENCES vehicles(id),
                        FOREIGN KEY (slot_id) REFERENCES slots(id)
                    );
                """);

                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS users (
                        user_id INT AUTO_INCREMENT PRIMARY KEY,
                        username VARCHAR(50) NOT NULL,
                        password VARCHAR(50) NOT NULL,
                        role ENUM('user', 'admin') NOT NULL
                    );
                """);
                
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
                if (rs.next() && rs.getInt(1) == 0) {
                    stmt.executeUpdate("INSERT INTO users (username, password, role) VALUES ('Raju', '1234', 'admin')");
                    stmt.executeUpdate("INSERT INTO users (username, password, role) VALUES ('Tasin', '1234', 'user')");
                }


            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "Database Connection/Initialization Error: " + ex.getMessage() + "\n" +
                    "Please ensure XAMPP/WAMP MySQL server is running.", 
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                    "MySQL JDBC Driver Not Found. Ensure JAR is added to Classpath.", 
                    "Driver Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}