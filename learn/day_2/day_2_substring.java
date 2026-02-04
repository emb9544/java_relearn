package learn.day_2;
import java.util.Scanner;
public class day_2_substring {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //.substring() = a method that extracts a part of a string
        // .substring(beginning index, ending index)
        
        String email;
        String username; 
        String domain;
        
        System.out.println("Enter your email address: ");
        email = scanner.nextLine();

        if(email.contains("@")){
             username = email.substring(0,email.indexOf("@") ); 
             domain = email.substring(email.indexOf("@") + 1 );

             System.out.println(username);
             System.out.println(domain);


             //this is how you CHEck if ur email contains the @ symbol
             // while using a substring to get the username and domain
             
        
        }
        else{
            
            System.out.println("need a valid email address");
        }

    
        

        scanner.close();

    }
        
    
}
