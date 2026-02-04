package learn.day_6;

public class Car {

    String make = "Ford"; 
    String model = "Mustang"; 
    int year = 2020;
    double price = 58000.99;
    boolean isRunning = false;


    void start(){
        isRunning = true; 
        System.out.println("You start the engine");
    }
    void stop(){
        System.out.println("You stop the engine");
    }
    void drive(){
        System.out.println("You drive the " + make);
    }

    void brake(){
        System.out.println("You brake the " + make);
    }

    
}
