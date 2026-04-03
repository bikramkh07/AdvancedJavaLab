import javax.swing.*;
import java.awt.*;

public class LoginPortal {
    public static void main(String[] args) {
        JFrame f = new JFrame("College Portal");
        f.setLayout(new FlowLayout());
        f.add(new JLabel("Username:"));
        f.add(new JTextField(10));
        f.add(new JLabel("Password:"));
        f.add(new JPasswordField(10));
        f.add(new JButton("Login"));
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("2.Bikram Khadka");
    }
}