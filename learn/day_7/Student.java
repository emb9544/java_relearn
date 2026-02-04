package learn.day_7;

public class Student extends Person {


    double gpa;
    
    Student(String first, String last, double gpa){
        super(first,last);
        //you use this when the parent has already have these attriubtes 
        this.gpa = gpa;

    }
    
}
