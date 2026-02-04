import java.util.Scanner;

public class day1_ifStatements {
    public static void main(String[] args){
        //if statements = perfoms a block of code if its condition is true


        
        Scanner scanner = new Scanner (System.in);

        int age; 
        String name; 
        boolean isStudent; 


        System.out.println("Enter your age: ");
        age =scanner.nextInt();

        System.out.println("Are you a student? (true/false) ");
        isStudent = scanner.nextBoolean();
        
        System.out.println("Enter your name: ");
        name = scanner.nextLine();

        //GROUP 1
         if(name.isEmpty() ){
            System.out.println("You did not enter your name");
         }
         else{
            System.out.println("Hello" + name + "!");
         }
// this is to check the names that are empty or not


        //GROUP 2
// this is for the age groups
        if(age >= 18){
            System.out.println("you are an adult");

        }
        else if(age >= 65){
            System.out.println("You are a senior citizen! ");

        }
        else if(age < 0 ){
            System.out.println("You have not been born yet");

        }
        else if(age == 0){
            System.out.println("you are a baby! ");

        }
        else{
            System.out.println("you are a minor");
        }

        //gROUP 3 

        // this checks to see if the user is a student or not

        if( isStudent){
            //this hold a value of true or false
            System.out.println("You are a student ");
        }
        else{
            System.out.println("You are not a student");
        }

        scanner.close();
    }
    
}
