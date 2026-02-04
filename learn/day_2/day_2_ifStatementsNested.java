package learn.day_2;

public class day_2_ifStatementsNested {

    public static void main(String[] args) {
        boolean isStudent = false; 
        boolean isSenior = true; 
        double price = 9.99; 

        if(isStudent){
            if(isSenior){
                System.out.println("You get a senior student discount of 20%!");
                 System.out.println("You get a student discount of 10%!");
                 price *= 0.7;
                /// this is saying if you are a student and a senior you get 20% off
            }
            else{
            System.out.println("You get a student discount of 10%!");

            price *= 0.9;
            } 
        } 
        else{
            if(isSenior){
                System.out.println("You get a senior discount of 20%");
            }
        }

        System.out.printf("the price of a ticket is: $%.2f",  price);
    }
}
