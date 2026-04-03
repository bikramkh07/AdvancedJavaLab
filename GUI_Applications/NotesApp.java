import javax.swing.*;

public class NotesApp {
    public static void main(String[] args) {
        JFrame f = new JFrame("Notes App");
        f.add(new JScrollPane(new JTextArea(10, 20)));
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("20.Bikram Khadka");
    }
}