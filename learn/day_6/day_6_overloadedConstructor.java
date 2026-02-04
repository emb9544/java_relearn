package learn.day_6;

public class day_6_overloadedConstructor {

    public static void main(String[] args) {
        
        //overloaded constructors = allow a class to have multiple constructors 
        // with different parameter lists 
        // enable objecrs to be initialized in various ways

        User user1 = new User("Maria"); 
        User user2 = new User("Bob", "buenoedilia@gmail.com"); 
        User user3 = new User("Sandy", "sandycheeks@gmail.com"); 
        System.out.println(user1.username);
        System.out.println(user2.username);
        System.out.println(user3.username);
    }
    
}
