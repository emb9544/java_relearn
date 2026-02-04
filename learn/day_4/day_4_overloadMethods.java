package learn.day_4;

public class day_4_overloadMethods {

    //overloaded methods = methods that share the same name, 
    //different parameters 
    // signature = name + parameters

    public static void main(String[] args) {

        String pizza = bakePizza("flat bread", "american cheese", "olives"); 
        System.out.println(pizza);

    }
    
    static String bakePizza(String bread){
        return bread + "pizza";

    }
    static String bakePizza(String bread, String cheese){
        return cheese + " " + bread + "pizza"; 
    }
    static String bakePizza(String bread, String cheese, String topping){
        return cheese + " " + bread + topping + "pizza"; 
    }
}
