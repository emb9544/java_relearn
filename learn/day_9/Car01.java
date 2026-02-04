package learn.day_9;

public class Car01 {

    String model; 
    int year;
    Engine engine; 

    //basic example of what a compositon does 

    Car01(String model, int year, String engine){
         this.model = model;
        this.year = year; 
        this.engine = new Engine(engine);

    }
        

    
}
