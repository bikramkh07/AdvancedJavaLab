import javax.swing.*;
import java.awt.*;

public class Calculator {
    public static void main(String[] args) {
        JFrame f = new JFrame("Calculator");
        f.add(new JTextField(), BorderLayout.NORTH);
        JPanel p = new JPanel(new GridLayout(4, 4));
        String[] b = { "7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", "C", "=", "+" };
        for (String s : b)
            p.add(new JButton(s));
        f.add(p);
        f.setSize(300, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("24.Bikram Khadka");
    }
}