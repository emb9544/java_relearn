package learn.day_5;
import java.util.*;
public class day_5_searchArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = {1, 2, 3, 4, 5,};
        String[] fruits = {"apple", "orange", "banana"};
        
        String target; 

        System.out.println("Enter a fruit to search for: ");

        target = scanner.nextLine();
        boolean isFound = false;



        for(int i = 0; i <  numbers.length; i++){
            if(fruits[i].equals(target)){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;

            }
        }

        if(!isFound){
            System.out.println("Element is not found");
        }
        scanner.close();
    }
    
}
