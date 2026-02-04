package learn.day_5;
import java.util.*;;
public class day_5_Arrays {
    
    public static void main(String[] args) {

        //array = a collection of value of the same data type 
        
        String[] fruits = {"apple", "orange", "pears"};

        int numOfFruits = fruits.length; 
        //this gives how many elements that are this array which is 4

        // for(int i = 0; i < fruits.length; i++){
        //     System.out.println(fruits[i ]);
        //     // this is getting apple, orange and pears 
        //     // if it was [0], it would only be apple 4times 
        // }

        /*If you need to sort an array this is what you will do  */

        Arrays.sort(fruits); 

        //you can fill in a word into the array using array.fill

        Arrays.fill(fruits, "pinapple");

        for(String fruit : fruits ){
            //for each 
            // create a varible calling its method ; fruit 
            // add the name of the array which is fruits 
        }
        
    }
}
