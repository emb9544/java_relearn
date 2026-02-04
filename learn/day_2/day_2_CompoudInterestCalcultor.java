package learn.day_2;

import java.util.Scanner;

public class day_2_CompoudInterestCalcultor {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate; 
        int timesCompounded; 
        int years; 
        double amount; 

        System.out.print("Enter the principal amount: ");

        principal = scanner.nextDouble();

        System.out.print("Enter the interest rate(in %): ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter the # of times compounded per year:");
        timesCompounded = scanner.nextInt();

        System.out.print("ENTER the # of yeats: ");


        years = scanner.nextInt();  

        amount = principal * Math.pow( (1 + rate / timesCompounded), timesCompounded * years );

        System.out.printf(" THE amount after %d years is $%.2f", years, amount );

        scanner.close();

        //Compound Interest Formula = A = P (1 + r/n)^nt
        // A = future value of investment/loan, including interest
        // P = principal investment amount (the initial deposit or loan amount)
        // r = annual interest rate (decimal)
        // n = number of times that interest is compounded per year
        // t = number of years the money is invested or borrowed for

        
    }
    
}
