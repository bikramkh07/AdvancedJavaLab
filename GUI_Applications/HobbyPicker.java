import javax.swing.*;
import java.awt.*;

public class HobbyPicker {
    public static void main(String[] args) {
        JFrame f = new JFrame("Hobby Picker");
        f.setLayout(new FlowLayout());
        f.add(new JCheckBox("Music"));
        f.add(new JCheckBox("Coding"));
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("9.Bikram Khadka");
    }
}