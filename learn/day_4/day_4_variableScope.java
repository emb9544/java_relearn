package learn.day_4;

public class day_4_variableScope {

    static int x = 3;// CLASS SCOPE

    //variable scope = where a variable can be accessed  

    //java likes to use the local variable first 
    //local scope are def in a method 
    //class scope are declared as a class,  declared in the entire class 
    public static void main(String[] args) {

        int x = 1; // LOCAL Variabel 
        System.out.println(x);
    }

    static void doSom(){
        int x = 2; // LOCAL scope 
    }
    
}
