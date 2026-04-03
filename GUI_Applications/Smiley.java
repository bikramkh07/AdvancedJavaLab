import javax.swing.*;
import java.awt.*;

public class Smiley extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawOval(50, 50, 100, 100);
        g.fillOval(75, 80, 10, 10);
        g.fillOval(115, 80, 10, 10);
        g.drawArc(75, 110, 50, 20, 0, -180);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Smiley");
        f.add(new Smiley());
        f.setSize(250, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("15.Bikram Khadka");
    }
}