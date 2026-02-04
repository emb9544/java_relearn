package learn.day_4;
import java.util.*;
public class day_4_nestedLoops {

    // nested loop = a loop inside another loop used oftern with 
    // used often with matruces or data structures and algo (mainly using in matrix problems)

    public static void main(String[] args) {
    //     for(int i = 1; i<3; i++){

    //     for(int j = 1; j <= 9; j++){

    //     System.out.println(j + " ");
    // }
    // System.out.println();

    // }
    Scanner scanner = new Scanner(System.in);

    int rows; 
    int columns; 
    char symbols; 
        

        System.out.println("Enter the # of rowsa");
         rows = scanner.nextInt();

         System.out.println("Enter the numbers of columns");
         columns = scanner.nextInt();

         System.out.println("Enter the symbol to use");
         symbols = scanner.next().charAt(0);

         for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){

            System.out.print(symbols);
        }//j
            System.out.println();
         }// i
        

         scanner.close();

      
}// class 
}