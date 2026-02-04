package learn.day_3;
import java.util.*;
public class day_3_NumberGuessGame {
    public static void main(String[] args) {

        Random random = new Random(); 
        Scanner scanner = new Scanner(System.in);


        int guess;
        int attempts = 0;
        int min = 1; 
        int max = 100; 
        int randomNumber = random.nextInt(min, max + 1);

        System.out.println("Number Guessing Game");
        System.out.printf("Guess a number %d- %d,\n ", min, max);

        do{
            System.out.print("Enter a guess! ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < randomNumber){
                //guessing too low
                System.out.println("Too Low, try again! ");
            } else if(guess > randomNumber){
                System.out.println("Guessing too High! Try again! ");
                // if its too high
            } else{
                System.out.println("CORRECT! the number was: " + randomNumber);
                System.out.println(" number of attempts " + attempts);
            }

        } while(guess != randomNumber);
        // keep playing while out guess does not equal to the random number
        

        scanner.close(); 
    }



    
    
}
