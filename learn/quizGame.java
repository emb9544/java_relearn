package learn;
import java.util.*;
import java.util.Scanner;
public class quizGame {
    public static void main(String[] args) {
        String[] questions = { "What begins with T ends with T and has T in it?", 
                              "What has a neck but no head?",
                             "What is full of holes but still holds water? "};

        String[][] options = {{"1. A teapot", "2. A tree", "3. None of the above"},
                               {"1. nothing", "2. a bottle", "3. none of the above"}, 
                               {"1. a rock", "none of the above", "3. a sponge"}};
        
        int[] answers = {1, 2, 3 };

        int score = 0; 
        int guess; 

        Scanner scan = new Scanner(System.in); 
        System.out.println("Quiz Game!!");

        for(int i= 0; i< questions.length; i++){
            System.out.println(questions[i]);

            for(String option: options[i]){
                System.out.println(option);

            }
            System.out.println("Enter a guess: ");
            guess = scan.nextInt();

            if(guess == answers[i]){
                System.out.println("correct");

            }else{

                System.out.println("wrong");
            }
        }


        scan.close();




        
    }
    
}
