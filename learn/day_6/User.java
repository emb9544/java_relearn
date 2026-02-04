package learn.day_6;

public class User {

    String username;
    String email; 
    int age; 

    User(){
        this.username ="Guest";
        this.email = "not provided";
        this.age = 0; 
    }

    User(String username){
        this.username = username; 
        this.email = "Not Provided";
        this.age = 0; 

    }
    
    User(String username, String email){
        this.username = username; 
        this.email = "Not Provided";
        this.age = 0; 

    }

    User(String username, String email, int age){
        this.username = username; 
        this.email = "Not Provided";
        this.age = 0; 

    }
}
