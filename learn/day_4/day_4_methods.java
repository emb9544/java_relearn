package learn.day_4;

public class day_4_methods {

    //methods = a block of reusble code that is executed when called ()
    public static void main(String[] args) {

        // String name = "Edilia"; 
        // int age = 25; 

        // happyBirthday(name, age);
        // System.out.println(cube(3));

        // String fullName = "Edilia BUeno" ;
        // System.out.println(fullName);

        int age = 21; 
        if(ageCheck(age)){
            System.out.println("You may sign up! ");
        }else{
            System.out.println("May be 18+ to sign up..");
        }
        
    }
    static void happyBirthday(String name, int age){
        System.out.println("Happy Birthday " + name);
        System.out.println("You are " + age + " years old");
    }

    static double square(double number) {
        return number * number;
    }
    static double cube (double number){
        return number * number * number;
    }
    String getFullName(String first, String last){
        return first + " " + last;    
    }
    static boolean ageCheck(int age){
        if(age >= 18){
            return true; 
        } else {
            return false; 
        }
    }
    // static void happyBirthday(String name, int age){
    //     // System.out.println("Happy Birthday");
    //     // System.out.println("Happy Birthday" + name);
    // }
}
