import javax.swing.*;

public class FileMenuDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("File Menu Demo");
        JMenuBar mb = new JMenuBar();
        JMenu menu = new JMenu("File");
        menu.add(new JMenuItem("Open"));
        mb.add(menu);
        f.setJMenuBar(mb);
        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("23.Bikram Khadka");
    }
}