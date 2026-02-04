public class day1_arithmeticOper {

    public static void main(String[] args){


        //ARITHMETIC OPERATORS

        int x = 10; 
        int y = 3; 
        int z; 

        z = x + y ; 
        //addition 

        z = x - y ;
        //subtraction
        z = x * y ;
        //multiplication
        z = x / y ;
        //division

        z = x % y ;
        //modulus (remainder)

        
        //Augmented Assignment Operators

        x += y; 
        //addition x = x + y
        x -=y ;
        //subtraction x = x - y
        x *= y;
        //multiplication x = x * y
        x /= y;
        //division x = x / y
        x %= y;
        //modulus x = x % y


        System.out.println("x += y: " + x); // x = x + y

        //increment and decrement operators

        z = 1; 
        z++; // increment by 1
        z--; // decrement by 1


        //order of operations [PEMDAS]

    double results = 7 + 3 * 6 / 2 - 1; 


    }

}
