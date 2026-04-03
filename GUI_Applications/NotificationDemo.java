import javax.swing.*;

public class NotificationDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Notification Demo");
        JCheckBox cb = new JCheckBox("Notifications");
        cb.addItemListener(e -> System.out.println("Active: " + cb.isSelected()));
        f.add(cb);
        f.setSize(200, 100);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("14.Bikram Khadka");
    }
}