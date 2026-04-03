import javax.swing.*;
import java.awt.*;

public class LogoDesigner extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawRect(50, 50, 100, 50);
        g2.fillOval(160, 50, 50, 50);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Logo Designer");
        f.add(new LogoDesigner());
        f.setSize(400, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("6.Bikram Khadka");
    }
}