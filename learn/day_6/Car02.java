package learn.day_6;

public class Car02 {

    String model; 
    String color; 

    Car02(String model, String color){
        this.model = model;
        this.color = color; 
    }

    void drive(){
        System.out.println("You drive the " + this.color + this.model);
    }
    
}
