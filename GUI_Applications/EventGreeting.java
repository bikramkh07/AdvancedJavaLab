import javax.swing.JOptionPane;
public class EventGreeting {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("Enter Name:");
        JOptionPane.showMessageDialog(null, "Welcome " + name);
        System.out.println("Bikram Khadka");
    }
}