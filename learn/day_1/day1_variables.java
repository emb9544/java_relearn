public class day1_variables {

    /*
    1. declaration
    2. assignment 

    Primitive data types: delcare store actual values in memory
    - int can store whole numbers
    - double can store decimal values
    - char can store single characters
    - boolean can store true or false
    - float can store decimal values
    - long can store large whole numbers
    - short can store small whole numbers
    - byte can store very small whole numbers

    Reference data types: type of memory addresses to objects 
    - String
    - Arrays
    - Classes
    - Interfaces
    - Enums
    3. initialization

    Key difference: When you assign a reference to another variable,
    both variables point to the same object:

    
    */
    public static void main(String[] args) {


        int age = 30;
        int year = 2025; 
        int quantity = 1 ; // declaration
    

        double price = 19999.99; 
        double gpa = 3.5;
        double temperature = -12.5; 

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        boolean isStudent = true;
        boolean forSale = false; 
        boolean isOnline = true; 


        String name = "Edilia"; 
        String food = "Pizza";
        String email = "fakecat@gmail.com"; 
        String car = "Toyota";
        String color = "red";

        // System.out.println("Hello" + name );
        // System.out.println("You are" + age + " years old.");
        // System.out.println("Your gpa is: " + gpa ); 
        // System.out.println("your average letter grade is" + grade);
        
        System.out.println("Your choice is a" + color + " " + year  + " " + car);
        System.out.println("the price is: " + currency + price );

        if(forSale){
            System.out.println("there is a" + car + "for sale");
        }
        else{
            System.out.println("The " + car + " is not for sale");
        }
    }
}



        