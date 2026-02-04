package learn.day_3;

public class day_3_logicalOperators {

    //contain method checks if a string contains a specific substring 

    // && = ANd 
    // || = OR
    /// ! = NOT 
    public static void main(String[] args) {

        double temp = 20; 
        boolean isSunny = true; 


    if(temp <= 30 && temp >= 0 && isSunny ){
        System.out.println("The weather is GOOD");
        System.out.println("It is sunny outside");
    }
    else if(temp <= 30 && temp >= 0 && !isSunny){
        System.out.println("The weather is GOOD");
        System.out.println("It is Cloudy outside");

    }
    else if (temp > 30 || temp < 0){
        System.out.println("the weather is bad");
    }
        
    }
    
    
    
}
