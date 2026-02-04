package learn.day_9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Arraylist {
    public static void main(String[] args) {

        /*Array List = a resizeable array that stores obejct (Autoboxing).
        Arrays are fixed in size, but ArrayLists can chnge; */

        // ArrayList<Integer> list = new ArrayList<>(); 

        // // it will be storing integars 

        // list.add(3);
        // list.add(2);
        // list.add(1);

        // System.out.println(list);

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("apple");
        fruits.add("pear");
        fruits.add("coconut");
        
            // it is like removing something
        //fruits.remove(0);

        // this will be replacing 
        // fruits.set(0, "PINE");

        //this is getting a specifc element in the array
        System.out.println(fruits.get(1));

        Collections.sort(fruits);
        System.out.println(fruits);

        for(String fruit: fruits){
            System.out.println(fruits);
        }

        

        
    }
    
}
