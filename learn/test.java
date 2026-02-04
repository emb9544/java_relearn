package learn;
import java.util.*;

public class test {


    

    
    public static void main(String[] args) {

        

       School[] students =  new School[5];

       students[0] = new School("Edilia", 0);
       students[1] = new School("Maria", 3);
       students[2] = new School("John", 12);
       students[3] = new School("Maria", 5);

       for(int i=0; i < students.length; i++){
            students[i].displayInfo();
       }

     
       School.total();

        
    }
    
}
