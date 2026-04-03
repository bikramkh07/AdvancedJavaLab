import javax.swing.*;
import java.awt.color.ColorSpace;
import java.awt.image.ColorConvertOp;
import java.awt.image.BufferedImage;
import java.net.URL;
import javax.imageio.ImageIO;

public class ImageEditor {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Simple Image Editor");

            try {
                URL url = ImageEditor.class.getResource("/image.jpg");
                if (url == null)
                    throw new Exception("Image not found");

                // We load it as a BufferedImage to manipulate pixels
                BufferedImage img = ImageIO.read(url);
                JLabel display = new JLabel(new ImageIcon(img));

                JButton grayBtn = new JButton("Convert to Grayscale");
                grayBtn.addActionListener(e -> {
                    // Create the grayscale operation
                    ColorConvertOp op = new ColorConvertOp(ColorSpace.getInstance(ColorSpace.CS_GRAY), null);

                    // We create a NEW destination image to ensure the change is caught
                    BufferedImage grayImage = op.filter(img, null);

                    // CRITICAL: Re-set the icon so the JLabel knows it needs to redraw
                    display.setIcon(new ImageIcon(grayImage));
                    System.out.println("Image converted to grayscale.");
                });

                f.add(display);
                f.add(grayBtn, "South");
                f.pack();
                f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                f.setVisible(true);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("18.Bikram Khadka");
            }
        });
    }
}