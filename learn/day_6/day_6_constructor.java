package learn.day_6;
import java.util.*;

import javax.sound.sampled.SourceDataLine;
public class day_6_constructor {

    public static void main(String[] args) {
        //Constructor = a special method to initialize objects 
        //You can pass arguments to a constructor 
        // and set up initial values 

        student student1 = new student("Bob", 30, 3.2);
        student student2 = new student("Maria", 24, 35); 

        student1.study();
        student2.study();

        
        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);


        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);
    }



    
}
