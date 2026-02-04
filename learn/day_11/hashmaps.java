package learn.day_11;

import java.util.HashMap;

public class hashmaps {
    public static void main(String[] args) {
        

        //Hashmap = a data structure that stores key values pairs
        //kays are unique, but values can be duplicated 
        //does not maintain any order, but is memory efficient 
        //HashMap<Key, Value> 

        //do not do the duplicate keys 


        HashMap<String, Double> map = new HashMap<>();

        map.put("apple", 0.50);
        map.put("orange", 0.75); 
        map.put("banana", 0.25); 

        ///map.remove("apple");
        
        System.out.println(map.get("apple"));

        //checking if the map contain any apples 
        if(map.containsKey("apple")){
            System.out.println(map.get("apple"));
        } else{
            System.out.println("Key not found");
        }
        //if a map contains a value 
        //containsValue(1.00)

        //the size of the map
        System.out.println(map.size());

        for(String key: map.keySet()){
            //for every keys set our keys 
            System.out.println(key + " : $" + map.get(key));
        }
    }
    
}
