package bound;
import java.beans.*;

public class BoundPerson {
    private String name;
    private PropertyChangeSupport support =  new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener pcl){
         support.addPropertyChangeListener(pcl);
    }

    public void setName(String newName) {
        String oldName = this.name;
        this.name= newName;
        support.firePropertyChange("name",oldName,newName);
    }
    
}
