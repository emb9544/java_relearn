package learn.day_3;
import java.util.*;
public class day_3_CalcuatorSwitches {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        double num1; 
        double num2; 
        char operator; 
        double result = 0; 
        boolean validOopertor = true; 


        System.out.println("Enter the first number: ");

        num1 = scanner.nextDouble(); 

        System.out.println("Enter an operator ( +, -, *, /): ");
        operator = scanner.next().charAt(0);

        System.out.println("Enter the second number: ");

        num2 = scanner.nextDouble(); 

        switch(operator){
            case '+'-> result = num1 + num2; 
            case '-' -> result = num1 - num2; 
            case '*' -> result = num1 * num2; 
            case '/' -> {
                if(num2 ==0){
                    System.out.println("Cannot divide bt zero");
                    validOopertor = false; 
                }
                else{
                    result = num1 / num2;
                }
            } 
        }

        System.out.println(result);
        scanner.close(); 

        
        
    }
    
}
