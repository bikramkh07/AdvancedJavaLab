import java.sql.*;

public class ViewDB {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeedb", "root", "");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees");
            
            System.out.println("========================================");
            System.out.println("      CURRENT DATABASE RECORDS          ");
            System.out.println("========================================");
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");
                System.out.printf("| ID: %-4d | Name: %-15s | Salary: $%.2f |\n", id, name, salary);
            }
            System.out.println("========================================");
            
            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
