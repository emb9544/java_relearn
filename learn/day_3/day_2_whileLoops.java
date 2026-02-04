package learn.day_3;

import java.util.Scanner;

public class day_2_whileLoops {

    //while: checks condition FIRST, then executes
///do-while: executes FIRST, then checks condition

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String name = ""; 

        while(name.isEmpty()){
            System.out.println("Enter your name: ");
            name = scanner.nextLine();

        }

        System.out.println("Hello" + name);


        scanner.close(); 
        
    }
    
}
