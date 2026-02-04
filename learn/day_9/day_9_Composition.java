package learn.day_9;

public class day_9_Composition {
    public static void main(String[] args) {
        //Composition = represents a "part-of" relationships between objects 
        // For example, an English is 'part of' a Car
        //allow complex objects to be constructed from smaller objects

        Car01 car = new Car01("Ford", 2025, "V8");
        System.out.println(car.model);
         System.out.println(car.year);
         System.out.println(car.engine.type);
         //this is part of the composition 
    }
    }

