import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBSetup {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "");
            Statement stmt = con.createStatement();
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS employeedb");
            stmt.executeUpdate("USE employeedb");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS employees (id INT PRIMARY KEY, name VARCHAR(100) NOT NULL, salary DOUBLE NOT NULL)");
            System.out.println("===================================================");
            System.out.println("SUCCESS: Database 'employeedb' and table created!");
            System.out.println("===================================================");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
