package learn.day_8;

public class day_8_interfaces {

    public static void main(String[] args) {
        //Interface = a blueprint for a class that specifics a set of abstract methods 
        // that implementing classes MUST define 
        //supports multiple inherutance-like behavior.


        Rabbit rabbit = new Rabbit();
        Hawk hawk = new Hawk();
        Fish fish = new Fish();
        rabbit.flee();
        hawk.hunt();
        fish.flee(); 
        fish.hunt(); 
        
    }
    
}
