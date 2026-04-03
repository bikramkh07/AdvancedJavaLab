import javax.swing.*;

public class DashboardTabs {
    public static void main(String[] args) {
        JFrame f = new JFrame("College Dashboard");
        JTabbedPane tp = new JTabbedPane();
        tp.add("Home", new JPanel());
        tp.add("Grades", new JPanel());
        f.add(tp);
        f.setSize(400, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("5.Bikram Khadka");
    }
}