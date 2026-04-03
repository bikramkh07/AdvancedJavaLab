import javax.swing.*;
import java.net.URL;

public class PhotoViewer {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Photo Viewer");

            ImageIcon photoA = loadImage("a.jpg");
            ImageIcon photoB = loadImage("b.jpg");

            JLabel viewer = new JLabel(photoA);
            JPanel navPanel = new JPanel();
            JButton btnA = new JButton("Photo A");
            JButton btnB = new JButton("Photo B");

            btnA.addActionListener(e -> {
                viewer.setIcon(photoA);
                f.pack();
            });
            btnB.addActionListener(e -> {
                viewer.setIcon(photoB);
                f.pack();
            });

            navPanel.add(btnA);
            navPanel.add(btnB);

            f.add(viewer);
            f.add(navPanel, "South");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.pack();
            f.setVisible(true);
        });
    }

    private static ImageIcon loadImage(String path) {
        URL url = PhotoViewer.class.getResource(path);
        System.out.println("17.Bikram Khadka");
        return (url != null) ? new ImageIcon(url) : null;
    }
}