package beaninfo;

import java.beans.*;

public class PersonBeanInfo extends SimpleBeanInfo{

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try{
            PropertyDescriptor nameDesc = new PropertyDescriptor("name",beans.Person.class);
            PropertyDescriptor ageDesc = new PropertyDescriptor("age",beans.Person.class);
            nameDesc.setDisplayName("FullName");
            ageDesc.setDisplayName("Current Age");

            return new PropertyDescriptor[]{
                nameDesc,ageDesc
            };
        }catch(IntrospectionException e){
            return null;
        }

    }
}
