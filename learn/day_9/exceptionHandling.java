package learn.day_9;
import java.util.*;

public class exceptionHandling {
    public static void main(String[] args) {

        //Exception = an event that interrupts the normal flow of a program 
        //(Dividing bt zero, file not found, mismtach input type)
        //Surround any danerogus code with a try{} block 
        // try{}, catch{}, finally{}

        Scanner scanner = new Scanner(System.in);

        try{
            System.out.println("Enter a number: ");
            int num = scanner.nextInt();
            System.out.println(num);
        }
        // catch(InputMismatchException e){
        //     System.out.println("that was not a number");
        // }
        // catch(ArithmeticException e){
        //     System.out.println("lord dont divde");

        // }
        catch(Exception e){
            //safety net  to catch any errors in advance
            System.out.println("Something went wrong");
        }
        finally{
            scanner.close();
        }
        
    }
    
}
