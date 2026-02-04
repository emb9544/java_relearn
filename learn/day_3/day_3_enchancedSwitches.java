package learn.day_3;
import java.util.*;
public class day_3_enchancedSwitches {

    //Enchanced switch = a replacemnet to many else if statements 
    
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); 
        System.out.println("Please Enter a Day");
        String day = scanner.nextLine(); 


    // switch(day){
    //     case "Monday" -> System.out.println("It is a week day");
    //     case "Tuesday" -> System.out.println("its a weekday again ");
    //     case "Wednesday" -> System.out.println(" UGH, weekday");
    //     case "Thursday" -> System.out.println("still weekday");
    //     case "Friday" -> System.out.println("weekday..");
    //     case "Saturday" -> System.out.println("WEEKENDD!!");
    //     case "Sunday" -> System.out.println("WEEKENDD!!");
    //     default -> System.out.println(day + " is not a day ");
        
    switch(day){
        case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("weekday..");
        case "Saturday", "Sunday" -> System.out.println("WEEKENDD!!");
        default -> System.out.println(day + " is not a day ");
      

    }//main switch 
          scanner.close();
    }//main

    
    
}
