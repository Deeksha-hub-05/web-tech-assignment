package constrained;

import java.beans.*;

public class MainConstrainedTest {
    public static void main(String[] args) {

        ConstrainedPerson person = new ConstrainedPerson();

        person.addVetoableChangeListener(new VetoableChangeListener() {
            @Override
            public void vetoableChange(PropertyChangeEvent evt) throws PropertyVetoException {
                System.out.println("Trying to change age to: " + evt.getNewValue());
            }
        });

        try {
            person.setAge(20);   
            System.out.println("Age set to: " + person.getAge());

            person.setAge(15);  
        } catch (PropertyVetoException e) {
            System.out.println("Change rejected: " + e.getMessage());
        }
    }
}
