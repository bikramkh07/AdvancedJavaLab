import javax.swing.*;
import java.awt.*;

public class TextStyle {
    public static void main(String[] args) {
        JFrame f = new JFrame("Text Style");
        JLabel l = new JLabel("Mini Word", SwingConstants.CENTER);
        l.setFont(new Font("Serif", Font.BOLD, 24));
        f.add(l);
        f.setSize(300, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("7.Bikram Khadka");
    }
}