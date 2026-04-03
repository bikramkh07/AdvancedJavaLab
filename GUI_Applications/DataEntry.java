import javax.swing.*;
import java.awt.*;

public class DataEntry {
    public static void main(String[] args) {
        JFrame f = new JFrame("Data Entry");
        f.setLayout(new GridLayout(3, 2));
        f.add(new JLabel("Name:"));
        f.add(new JTextField());
        f.add(new JLabel("Office ID:"));
        f.add(new JTextField());
        f.add(new JButton("Save"));
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("19.Bikram Khadka");
    }
}