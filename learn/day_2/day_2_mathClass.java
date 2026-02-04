package learn.day_2;
import java.util.Scanner;
public class day_2_mathClass {
    public static void main(String[] args) {

        // double result; 

        // result = Math.pow(2,3); 
        // result = Math.abs(-5);
        // result = Math.sqrt(64);
        // result = Math.round(3.14); 
        // result = Math.ceil(3.14); 
        // result = Math.floor(3.99);
        // result = Math.max(10,20);
        // result = Math.min(10,20);

        // System.out.println(result);

        Scanner scanner = new Scanner(System.in);

        double a; 
        double b; 
        double c; 

        System.out.println("Enter the length of side A: ");
        a = scanner.nextDouble(); 


        System.out.println("Enter the length of side B:");
        b = scanner.nextDouble();

        c = Math.sqrt( Math.pow(a,2) + Math.pow(b,2) );
        // c = Math.sqrt( (a*a) + (b*b) );

        System.out.println("the hypotenuse is: " + c + "cm ") ;

        scanner.close();

        
    }
    
}
