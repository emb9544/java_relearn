package learn.day_5;

import java.util.*;

import java.util.Scanner;

public class day_5_diceRollerGame {

    public static void main(String[] args) {

        
        Scanner scanner = new Scanner(System.in); 
        Random random = new Random();

        //DECLARING THE VARIABLES  
         int numOfDice; 
         int total = 0;
        //GET # of DICE FROM THE USER 

        System.out.println("Enter the number of dice to roll: ");

        numOfDice = scanner.nextInt(); 

        //check if  # of DICE > 0

        //ROLL ALL THE DICE
        if(numOfDice > 0){

            for(int i = 0; i < numOfDice; i++){
                int roll = random.nextInt(1, 7); 
                printDie(roll);
                System.out.println("you rolled: " + roll);
                total = total + roll; 
            }
            System.out.println("total" + total);
            
        } else{
            System.out.println("Enter of dice must be greater than 0");
        }

        //check if  # of DICE > 0
        //ROLL ALL THE DICE
        //GET THE TOTAL 
        //DISPLAY ASCII OF DICE

        scanner.close(); 
        
    }
    static void printDie(int roll){
        String dice1 = """
                -----
                |    |
                |    |
                |    |
                ------
                """;


    }
    
}
