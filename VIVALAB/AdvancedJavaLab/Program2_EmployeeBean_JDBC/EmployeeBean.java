import java.io.Serializable;

public class EmployeeBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private double salary;

    public EmployeeBean() {}

    public EmployeeBean(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "EmployeeBean [ID=" + id + ", Name=" + name + ", Salary=" + salary + "]";
    }
}
