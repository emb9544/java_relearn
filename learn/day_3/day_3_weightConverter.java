package learn.day_3;
import java.util.Scanner;
public class day_3_weightConverter {

    public static void main(String[] args) {


        Scanner scanner = new Scanner (System.in);

        double weight; 
        double newWeight; 
        int choice; 
        // this will be where the user can input their option

         //welcome message 

        //prompt for user choice 
       
        System.out.println("Weight conversion program ");
        System.out.println("1. Convert kilograms to pounds ");
        System.out.println("2. Convert pounds to kilograms ");

        System.out.println("Choose an option (1 or 2): ");

        choice = scanner.nextInt();

       

        //option 1: Convert kilograms to pounds

        if(choice == 1){
            System.out.println("Enter weight in lbs");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.println("new weight is : " + newWeight);
        }
        else if(choice == 2){ 
            System.out.println("Enter weight in kgs");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.println("new lbs is : " + newWeight);
            
        }
        else{
            System.out.println("Not a valid choice");
        }

        //option 2: Convert pounds to kilograms

        //else  print not a valid choice 

    }
    
}
