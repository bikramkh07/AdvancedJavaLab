import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WelcomeApp extends JFrame implements ActionListener {

    JTextField textField;
    JButton button;

    public WelcomeApp() {
        setTitle("Welcome App - BIKKHA");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));

        textField = new JTextField(15);
        button = new JButton("Click here");
        button.addActionListener(this);

        add(textField);
        add(button);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(
                this,
                "Welcome BIKKHA",
                "Message",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        new WelcomeApp();
    }
}
