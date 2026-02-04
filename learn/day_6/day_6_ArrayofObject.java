package learn.day_6;

public class day_6_ArrayofObject {
    public static void main(String[] args) {
        
        Car02 car1 = new Car02("Toyota", "blue");
        Car02 car2 = new Car02("Audi", "green");  
        Car02 car3 = new Car02("Medz", "pink"); 

        Car02[] cars = {car1, car2, car3};

        for(int i = 0; i < cars.length; i++){
            cars[i].drive();
        
        }
    }
    
}
