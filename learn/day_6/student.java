package learn.day_6;

public class student {
    String name ; 
    int age; 
    double gpa; 
    boolean isEnrolled; 

    student(String name, int age, double gpa){
        this.name= name; 
        this.age = age; 
        this.gpa = gpa;
        this.isEnrolled = true;

        //this is declaring it as an object 

    }

    void study(){
        System.out.println(this.name + "is studying");
    }
    
}
