package learn.day_8;

public class day_8_toString {
    public static void main(String[] args) {
        //toString() = method inherited from the Object class. 
        // Used to return a string representation of an object 
        // By default, it return a hash code as a unique identifer 
        // It can be overridden to provide meaningful details

        Car car = new Car("Ford", "Mustang", 2025, "RED");
            System.out.println(car);

            
    
}
}