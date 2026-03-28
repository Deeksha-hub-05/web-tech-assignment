package constrained;
 import java.beans.*;

 public class ConstrainedPerson {
    private int age;
    private VetoableChangeSupport vetoSupport = new VetoableChangeSupport(this);

    public void addVetoableChangeListener(VetoableChangeListener vcl){
        vetoSupport.addVetoableChangeListener(vcl);

    }
    public void setAge(int newAge) throws PropertyVetoException {
        if(newAge<18){
            throw new PropertyVetoException("Age must be at least 18", new PropertyChangeEvent(this,"age",this.age,newAge));

        }
        vetoSupport.fireVetoableChange("age",this.age ,newAge);
        this.age=newAge;
    }
    public int getAge(){
        return age;
    }
 }