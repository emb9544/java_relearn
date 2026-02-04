package learn.day_7;

public class day_7_super {
    public static void main(String[] args) {
        //super = refers to the parent class (subclass <- superclass)
        // used in constructors and method overriding 
        //Calls the parent constructor to initialize attributes

        Person person = new Person("Edilia", "Bueno");
        Student student = new Student("Harry", "Bueno", 3.0);
        
        person.showName();
    }
    
}
