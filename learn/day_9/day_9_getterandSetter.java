package learn.day_9;

import javax.sound.sampled.SourceDataLine;

public class day_9_getterandSetter {
    public static void main(String[] args) {
        // they help protect object data and add rules for accessing or modifying them.
        // GETTERS = methods that make a field READABLE.
        // SETTERS = methods that make a field writeable.
        
        Car car = new Car("Charger", "Yellow", 10000);
        
        // *an example of SETTERS as being writeable* car.setModel("Corrective");
        car.setColor("Blue") ;
        car.setPrice(5000);
        
       // car.model = "Corvette";
        System.out.println(car.getModel() + " " + car.getColor() + " " + car.getPrice());
    }
}
