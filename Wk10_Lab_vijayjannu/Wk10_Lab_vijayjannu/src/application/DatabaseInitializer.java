package application;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {
        try {
            // 1) Connect to MySQL WITHOUT selecting a DB
            Connection con = java.sql.DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC",
                    "root",
                    "nithin"
            );

            Statement st = con.createStatement();

            // 2) CREATE DATABASE if NOT EXISTS
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS employment_db");

            System.out.println("Database created or already exists.");

            st.close();
            con.close();

            // 3) Reconnect to the new database to create tables
            Connection con2 = DatabaseConnection.getConnection();
            Statement st2 = con2.createStatement();

            // 4) CREATE TABLE if NOT EXISTS
            String sql = """
                CREATE TABLE IF NOT EXISTS applications (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    firstname VARCHAR(100),
                    current_address VARCHAR(255),
                    contact_number VARCHAR(50),
                    email VARCHAR(150),
                    highest_education VARCHAR(150),
                    gender VARCHAR(20),
                    date_available DATE,
                    desired_position VARCHAR(150),
                    desired_salary VARCHAR(100),
                    authorized VARCHAR(5),
                    relatives VARCHAR(5),
                    relatives_explain VARCHAR(255),
                    comments TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

            st2.executeUpdate(sql);

            System.out.println("Table 'applications' created or already exists.");

            st2.close();
            con2.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
