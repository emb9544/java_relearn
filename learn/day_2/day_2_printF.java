package learn.day_2;

public class day_2_printF {

    public static void main(String[] args) {


        // printf() = an optional method to control, format, 
        // and display text to the console window

        // String name = "Spongebob"; 
        // char firstLetter = 'S'; // uses %c for characters
        // int age = 30; // uses %d for integers
        // double height = 60.5; // uses %f for floating point numbers
        // boolean isEmployed = true; //uses %b for booleans

        // System.out.printf("Hello %s\n ", name);

        // System.out.printf("Your name starts with a %c\n", firstLetter);

        // System.out.printf("You are %d years old\n", age);

        // System.out.printf("You are %f inches tall\n ", height);

        // System.out.printf("EMPLOYED: %b\n", isEmployed);

        // System.out.printf("%s is %d years old", name, age);


        //PRICE FORMAT EXAMPLE

        // + = output a plus 
        // , = comma grouping separator
        // ( = negative numbers displayed in parentheses
        // space = display a space before positive numbers

        // double price1 = 9.99; 
        // double price2 = 5.99;
        // double price3 = 3.99;  

        // System.out.printf("%+f\n", price1);
        // System.out.printf("%,.2f\n", price2);
        // System.out.printf("%(.3f\n", price3);


        ///WIDTH 
        /// 0 = zero padding 
        /// number = right justified padding 
        /// negative number = left justified padding
        int id1 = 1;
        int id2 = 23; 
        int id3 = 456;
        int id4 = 7890;

        System.out.printf("%04d\n", id1);
        System.out.printf("%04d\n", id2);
        System.out.printf("%04d\n", id3);
        System.out.printf("%04d\n", id4);
    }
}
