import java.beans.*;
import java.io.*;

public class Persist {
    public static void main(String[] args) throws Exception {
        // Save bean to XML
        XMLEncoder e = new XMLEncoder(new FileOutputStream("bean.xml"));
        StudentBean sb = new StudentBean();
        sb.setName("Bikram");
        sb.setRollNo(101);
        e.writeObject(sb);
        e.close();
        System.out.println("Bean saved to bean.xml");

        // Read bean back from XML
        XMLDecoder d = new XMLDecoder(new FileInputStream("bean.xml"));
        StudentBean loaded = (StudentBean) d.readObject();
        d.close();
        System.out.println("Loaded name: " + loaded.getName());
        System.out.println("Saved.");
        System.out.println("29.Bikram Khadka");
    }
}