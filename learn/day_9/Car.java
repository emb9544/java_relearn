package learn.day_9;

public class Car {

    // you can use final to make it finalize that its readable
   private String color;
    private final String model; 
   private  int price; 

    Car(String model, String color, int price){
        this.model = model; 
        this.color = color; 
        this.price = price; 
    }

    //THIS IS AN EXAMPLE OF GETTER  
    String getModel(){
        return this.model; 
    }

     String getColor(){
        return this.color; 
    }

     String getPrice(){
        return "$" + this.price; 
    }

    void setColor(String color){
        this.color = color; 


    }
    void setPrice(int price){
        if(price > 0){
            System.out.println("cant be less than zero");
        } else{
            this.price = price; 
        }
    }

    //     // *an example of SETTERS as being writeable* 
    // void setModel(String model){
    //     this.model = model;
    // }
    
}
