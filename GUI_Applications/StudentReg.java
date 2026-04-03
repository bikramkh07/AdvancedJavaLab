import javax.swing.*;
import java.awt.*;

public class StudentReg {
    public static void main(String[] args) {
        JFrame f = new JFrame("Student Registration");
        f.setLayout(new FlowLayout());
        f.add(new JLabel("Student:"));
        f.add(new JTextField(10));
        f.add(new JButton("Register"));
        f.setSize(250, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("25.Bikram Khadka");
    }
}