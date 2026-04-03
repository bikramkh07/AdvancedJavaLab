import javax.swing.*;
import java.awt.*;

public class DesignTool {
    public static void main(String[] args) {
        Color c = JColorChooser.showDialog(null, "Pick Color", Color.WHITE);
        System.out.println("Color: " + c);
        System.out.println("21.Bikram Khadka");
    }
}