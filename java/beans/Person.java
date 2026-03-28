package beans;

import java.io.Serializable;
 public class Person implements Serializable{

    //private properties
    private String name;
    private int age;

    public Person(){} // Default constructor i.e. no-argumnent constructor

    //public getter and setter methods

    public String getName(){
        return name;
    }
    public void setName(String name){
       this.name= name;
    }

    public int getAge(){
        return age;
    }
    
    public void setAge(int age){
        this.age=age;
    }
    

 }