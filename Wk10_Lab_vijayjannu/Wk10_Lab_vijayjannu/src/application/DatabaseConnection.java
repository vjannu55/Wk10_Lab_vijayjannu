package application;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    // Update these constants to match your MySQL installation
    private static final String URL = "jdbc:mysql://localhost:3306/employment_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "nithin"; // <-- change to your password

    public static Connection getConnection() {
        try {
            // load driver (optional on recent JDKs but safe)
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
