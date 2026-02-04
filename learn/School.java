package learn;

public class School {

    String name; 
    int grade; 

    static int totalStudent = 0;

    School(String name, int grade){
        this.name = name; 
        this.grade = grade; 
        totalStudent++;

    }

    static void total(){
        System.out.println("You have total of student " + totalStudent);
    }

     void displayInfo() {
        System.out.println(name + " - Grade: " + grade);
    }

}
