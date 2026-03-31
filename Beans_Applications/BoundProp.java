import java.beans.*;
public class BoundProp {
    private String name;
    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener l) { pcs.addPropertyChangeListener(l); }
    public void removePropertyChangeListener(PropertyChangeListener l) { pcs.removePropertyChangeListener(l); }

    public String getName() { return name; }
    public void setName(String n) {
        String old = name; name = n;
        pcs.firePropertyChange("name", old, name);
    }

    public static void main(String[] args) {
        BoundProp bp = new BoundProp();
        bp.addPropertyChangeListener(e ->
            System.out.println("Property changed: " + e.getPropertyName() +
                               " | Old: " + e.getOldValue() +
                               " | New: " + e.getNewValue())
        );
        bp.setName("Bikram");
        bp.setName("Khadka");
        System.out.println("Bound logic active.");
        System.out.println("Bikram Khadka");
    }
}