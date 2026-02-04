package learn.day_6;

public class day_6_OOJ {
    public static void main(String[] args) {
        //Object = an entity that holds data (attributes)
    // and can perform actions (methods )
    // it is a refernce data type 
       
        Car car = new Car(); 
        Car car2 = new Car(); 
        
       // System.out.println(car.model);
        // if you need the model of the object (cAR) you do this
        System.out.println(car.isRunning);
        car.start();

        System.out.println(car.isRunning);
        car.stop();

        System.out.println(car.isRunning);
        
    }
    
    }
    
