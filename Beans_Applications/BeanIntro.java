import java.beans.*;

public class BeanIntro {
    public static void main(String[] args) throws Exception {
        BeanInfo info = Introspector.getBeanInfo(StudentBean.class);
        System.out.println("Properties of StudentBean:");
        for (PropertyDescriptor p : info.getPropertyDescriptors())
            System.out.println("  " + p.getName());
        System.out.println("27.Bikram Khadka");
    }
}