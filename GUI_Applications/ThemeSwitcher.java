import javax.swing.*;
import java.awt.*;

public class ThemeSwitcher {
    public static void main(String[] args) {
        JFrame f = new JFrame("Theme Switcher");
        JButton b = new JButton("Toggle Dark Mode");
        b.addActionListener(e -> f.getContentPane().setBackground(Color.DARK_GRAY));
        f.add(b);
        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("5.Bikram Khadka");
    }
}