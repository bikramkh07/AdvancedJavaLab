import javax.swing.*;

public class ActionDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Action Demo");
        JButton b = new JButton("Click");
        b.addActionListener(e -> System.out.println("Button Clicked!"));
        f.add(b);
        f.setSize(200, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("12.Bikram Khadka");
    }
}