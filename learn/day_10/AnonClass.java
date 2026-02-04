package learn.day_10;

public class AnonClass {
    public static void main(String[] args) {
        //Anon class = a class that does not have a name. cannot be reused
        //add custom behavior without having to create a new class. 
        // often used for one times use (TimerTaks, Runnable, callbacks)


        Dog dog1 = new Dog();
        Dog dog2 = new Dog(){
            // this is an exmaple of an anon class
            @Override
            void speak(){
                System.out.println("dog says woof");
            }
        };
        
        dog1.speak();
        dog2.speak();

    }
    
}
