package learn.day_4;
import java.util.*;
public class day_4_breakingBank {
    static Scanner scanner = new Scanner(System.in);

    // when you are tryin to end a method, you usually return 0 
    public static void main(String[] args) {
        //JAVA Banking Program 

        //Declare Variables 
        
        double balance = 10.99; 
        boolean isRunning = true;
        int choice; 


        //Display Menu 

        while(isRunning){

        System.out.println("BANKING Program");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw ");
        System.out.println("4. Exit ");

        System.out.println("Enter your Choice (1-4): ");
        choice = scanner.nextInt();

        switch(choice){
            case 1 -> showBalance(balance);
            case 2 -> balance = balance + deposit();
            case 3 -> balance = balance - withdraw(balance); 
            case 4 -> isRunning = false; 
            default -> System.out.println("invalid choice");
        }

        }
        // exit 
        System.out.println("THank you have a nice day! ");
        scanner.close();
        
    }
//showBalance()
    static void showBalance(double balance){
        System.out.printf("$%.2f", balance);
    }

//deposit()
    static double deposit(){
        
        double amount; 

        System.out.println(" Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount < 0 ){
            System.out.println("amount cant be negative");
            return 0;
        }
        else{

            return amount;
        }
        
    }// deposit 
//withdrawl 
    static double withdraw(double balance){

        double amount; 
        System.out.println(" Enter the amount to be withdrawn: ");
        amount = scanner.nextDouble();
        if(amount > balance){
            System.out.println("YOU BROKE LOL   ");
            return 0; 
        } else if(amount < 0){
            System.out.println("Amount can not be negative");
            return 0; 
        } else {
            return amount; 
        }
        
    }
    
}
