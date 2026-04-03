import javax.swing.*;
import java.net.URL;

public class ThemeWallpaper {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Theme Wallpaper");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 1. Attempt to load images using the ClassLoader (looks in your src/bin
            // folders)
            ImageIcon icon1 = createImageIcon("/img1.jpg");
            ImageIcon icon2 = createImageIcon("/img2.jpg");

            // 2. Initialize Label with the first icon
            JLabel l = new JLabel();
            if (icon1 != null) {
                l.setIcon(icon1);
            } else {
                l.setText("Image 1 not found! Check your src folder.");
            }

            JButton b = new JButton("Switch Wallpaper");
            b.addActionListener(e -> {
                if (icon2 != null) {
                    l.setIcon(icon2);
                    f.pack(); // Re-adjust window size for the new image
                } else {
                    System.out.println("Image 2 not found!");
                }
            });

            // 3. Layout Setup
            f.add(l);
            f.add(b, "South");

            // 4. Display Logic
            f.pack(); // Adjusts window to the size of the image
            f.setLocationRelativeTo(null); // Centers window on screen
            f.setVisible(true);

            System.out.println("Running... Current User Dir: " + System.getProperty("user.dir"));
            System.out.println("Bikram Khadka");
        });
    }

    // Helper method to handle image loading safely
    protected static ImageIcon createImageIcon(String path) {
        URL imgURL = ThemeWallpaper.class.getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }
}