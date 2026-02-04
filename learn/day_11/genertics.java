package learn.day_11;

import java.util.ArrayList;

public class genertics {
    public static void main(String[] args) {
        //Generics = a concept where you can write a class, interface, or method
        //that is compatible with different data types 
        // <T> type parameter (placeholder that gets replaced with a real type )
        // <string> type argument (specifies the types )


        // ArrayList<String> fruits = new ArrayList<>();

        // // you need to know what you are storinf which is strings 

        // fruits.add("apple");

        // Box<String> box = new Box<>(); 

        // box.setItem("banana");
        // System.out.println(box.getItem());

        Product<String, Double> product = new Product<>("apple", 0.5); 

        System.out.println(product.getPrice());
    }
    
}
