package beaninfo;
import java.beans.*;

public class Test {
    public static void main(String[] args) throws Exception {

        BeanInfo info = new PersonBeanInfo();

        for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
            
                System.out.println(pd.getName() + " : " + pd.getDisplayName());

        }
    }
}
