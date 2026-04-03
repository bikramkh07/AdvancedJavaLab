import javax.swing.*;
import java.awt.event.*;

public class MouseDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Mouse Demo");
        f.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.out.println("Clicked: " + e.getPoint());
            }
        });
        f.setSize(300, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("13.Bikram Khadka");
    }
}