import javax.swing.*;
import java.awt.*;

public class TrafficSimulator extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(50, 20, 40, 40);
        g.setColor(Color.YELLOW);
        g.fillOval(50, 70, 40, 40);
        g.setColor(Color.GREEN);
        g.fillOval(50, 120, 40, 40);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Traffic Simulator");
        f.add(new TrafficSimulator());
        f.setSize(150, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("22.Bikram Khadka");
    }
}