import java.io.Serializable;

public class StudentBean implements Serializable {
    private String name;
    private int rollNo;

    public StudentBean() {
    }

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void setRollNo(int r) {
        rollNo = r;
    }

    public int getRollNo() {
        return rollNo;
    }

    public static void main(String[] args) {
        StudentBean sb = new StudentBean();
        sb.setName("Bikram");
        sb.setRollNo(101);
        System.out.println("Name: " + sb.getName());
        System.out.println("Roll No: " + sb.getRollNo());
        System.out.println("Bean ready.");
        System.out.println("26.Bikram Khadka");
    }
}