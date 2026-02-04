package learn.day_7;

public class day_7_interhanice {
    
     //Inheritance = one class inherits the attributes and methods from another class 
    // CHild <- Parent <- grandparent

    public static void main(String[] args) {

    Dog dog = new Dog(); 
    Cat cat = new Cat (); 
    Plant plant = new Plant();

    dog.eat();
    cat.eat(); 

    System.out.println(dog.isAlive);
    System.out.println(cat.isAlive);
        
    }
}
