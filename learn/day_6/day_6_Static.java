package learn.day_6;

public class day_6_Static {

    public static void main(String[] args) {

        //static = makes a variable or method belong to the class 
        // rather than to any specific object 
        // commonly used for utility methods or shared resources
        // you use it when tracking the total number of values in an object
        /*
        you only use it within that class only b
        */

        Friend friend1 = new Friend("Maria"); 
        Friend friend2 = new Friend("Bob"); 

       Friend.showFriend();
        
        
    }
    
}
