import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeDAO {

    private static final String URL      = "jdbc:mysql://localhost:3306/employeedb";
    private static final String USER     = "root";
    private static final String PASSWORD = "";

    public static void insertEmployee(EmployeeBean emp) {
        String sql = "INSERT INTO employees (id, name, salary) VALUES (?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt   (1, emp.getId());
            ps.setString(2, emp.getName());
            ps.setDouble(3, emp.getSalary());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee inserted successfully!");
                System.out.println(emp);
            }

            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        EmployeeBean emp = new EmployeeBean();
        emp.setId(1);
        emp.setName("BIKKHA");
        emp.setSalary(75000.00);
        insertEmployee(emp);
    }
}
