import java.util.Scanner;

public class day1_userInput {
    /* Scanner is a class in Java that allows you to read user 
    input from the console */
    // public static void main(String[] args){
    //     Scanner scanner = new Scanner(System.in); 

    //     System.out.println("Enter your name: ");
    //     String name = scanner.nextLine(); // reads user input until the Enter key is pressed
        
    //     System.out.print("Enter your age ");
    //     int age  = scanner.nextInt(); // reads an integer input from the user
       
    //     System.out.println("What is your gpa");
    //     double gpa = scanner.nextDouble(); // reads a double input from the user; 

    //     System.out.println("Are you a student? (true/false)");

    //     boolean isStudent = scanner.nextBoolean(); // reads a boolean input from the user

    //     System.out.println("Hello " + name );
    //     System.out.println("You are " + age + " years old. ");
    //     System.out.println("Your gpa is: " + gpa);
        

    //     if(isStudent) {
    //         System.out.println("You are a enrolled as a student.");

    //     }
    //     else{
    //         System.out.println(" You are NOT enrolled as a student");
    //     }


    //     scanner.close(); 
    // }
    

// THIS IS A COMMON ISSUE WHEN USING SCANNER TO READ MIXED INPUTS
// AFTER READING A NUMBER WITH nextInt() OR nextDouble(), THE NEWLINE CHARACTER
// LEFT IN THE INPUT BUFFER CAN CAUSE THE NEXT nextLine() CALL TO BE SKIPPED
// TO FIX THIS, WE CAN ADD AN EXTRA nextLine() CALL TO CONSUME THE LEFTOVER NEWLINE CHARACTER
    // public static void main(String[] args){
    //     Scanner scanner = new Scanner(System.in); 

    //     System.out.println("Enter your age: ");
    //     int age = scanner.nextInt();

    //     scanner.nextLine(); // consume the leftover newline character

    //     System.out.println("Enter your fav color");
    //     String color = scanner.nextLine();
        
    //     scanner.nextLine(); // consume the leftover newline character

    //     System.out.println("You are " + age + "years old " );
    //     System.out.println("You like the color" + color );

    // }

    public static void main(String[] args){

        //Calcuating area of a rectangle 

        double width = 0;
        double height = 0;
        double area = 0; 


        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the width");

        width = scanner.nextDouble(); 

        System.out.print("Enter the height");

        height = scanner.nextDouble();
        
        area = width * height;

        System.out.println("The area is: " + area + "cm squared");

        scanner.close();
    }
}
