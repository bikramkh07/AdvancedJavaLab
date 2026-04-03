import javax.swing.*;
import java.awt.*;

public class AppWizard {
    public static void main(String[] args) {
        JFrame f = new JFrame("Wizard");
        CardLayout cl = new CardLayout();
        JPanel p = new JPanel(cl);
        p.add(new JButton("Step 1: Start"), "1");
        p.add(new JButton("Step 2: Finish"), "2");
        f.add(p);
        JButton next = new JButton("Next");
        next.addActionListener(e -> cl.next(p));
        f.add(next, BorderLayout.SOUTH);
        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("4.Bikram Khadka");
    }
}