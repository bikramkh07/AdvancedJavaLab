import javax.swing.*;
import java.awt.event.*;

public class PhotoViewer {
    public static void main(String[] args) {
        JFrame f = new JFrame("Photo Viewer");
        // Place a.jpg and b.jpg in the same folder before running
        JLabel l = new JLabel(new ImageIcon("a.jpg"));
        l.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                l.setIcon(new ImageIcon("b.jpg"));
            }
        });
        f.add(l);
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("Bikram Khadka");
    }
}