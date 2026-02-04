package learn.day_11;

import java.util.Scanner;

public class enums {
    public static void main(String[] args) {
        //Enums = (Enumerations) a special kind of class that 
        //represent a fixed set of constants 
        // they improve code readability and are easy to maintain 
        //more efficient with switches when comparing Strings 
        
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Enter a day of the week:");
        String response = scanner.nextLine().toUpperCase();
        Day day = Day.SUNDAY;

        switch(day){
            case MONDAY,
                TUESDAY,
                WEDNESDAY,
                THURSDAY,
                FRIDAY -> System.out.println("it is a weekday"); 
            case SATURDAY, SUNDAY -> System.out.println("it is a weekEND"); 
        }
    }
}
