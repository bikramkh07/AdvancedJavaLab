import javax.swing.*;
import java.awt.*;
public class ImageEditor {
    public static void main(String[] args) {
        JFrame f = new JFrame("Image Editor");
        // Place image.jpg in the same folder before running
        ImageIcon icon = new ImageIcon("image.jpg");
        Image scaled = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        f.add(new JLabel(new ImageIcon(scaled)));
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); f.setVisible(true);
        System.out.println("Bikram Khadka");
    }
}