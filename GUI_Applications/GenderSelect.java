import javax.swing.*;
import java.awt.*;

public class GenderSelect {
    public static void main(String[] args) {
        JFrame f = new JFrame("Gender Select");
        f.setLayout(new FlowLayout());
        JRadioButton m = new JRadioButton("Male"), fe = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(m);
        bg.add(fe);
        f.add(new JLabel("Gender:"));
        f.add(m);
        f.add(fe);
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("8.Bikram Khadka");
    }
}