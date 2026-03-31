import javax.swing.*;
public class ThemeWallpaper {
    public static void main(String[] args) {
        JFrame f = new JFrame("Theme Wallpaper");
        // Place img1.jpg and img2.jpg in the same folder before running
        JLabel l = new JLabel(new ImageIcon("img1.jpg"));
        JButton b = new JButton("Switch");
        b.addActionListener(e -> l.setIcon(new ImageIcon("img2.jpg")));
        f.add(l); f.add(b, "South"); f.setSize(400, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); f.setVisible(true);
        System.out.println("Bikram Khadka");
    }
}