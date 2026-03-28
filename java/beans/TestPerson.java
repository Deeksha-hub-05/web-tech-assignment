package beans;

public class TestPerson {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.setName("Deeksha");
        p1.setAge(20);

        System.out.println("Name : " + p1.getName() + " \nAge : " + p1.getAge());
        
    }
    
}
