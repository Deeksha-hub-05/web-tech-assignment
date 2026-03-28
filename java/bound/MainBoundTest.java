package bound;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class MainBoundTest {
    public static void main(String[] args) {

        BoundPerson person = new BoundPerson();
        
        person.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                System.out.println("Property changed: " + evt.getPropertyName()+"\nOld Value: " + evt.getOldValue() +"\nNew Value: " + evt.getNewValue());
                
            }
        });

       
        person.setName("Deeksha");
        person.setName("Ankita");
    }
}