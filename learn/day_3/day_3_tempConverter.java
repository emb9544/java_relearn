package learn.day_3;
import java.util.Scanner;
public class day_3_tempConverter {
    
        public static void main(String[] args){

            Scanner scanner = new Scanner(System.in); 


            double temp; 
            double newTemp; 
            String unit; 

            System.out.print("Enter the temperature: ");
            temp = scanner.nextDouble();

            System.out.println("Convert to Celsius or Fahrenheit  (C or F): ");
            unit = scanner.next().toUpperCase(); 
            //single character 

            // (condition) ? true : false 

           newTemp = (unit.equals("C")) ?(temp - 32) * 5/9 : (temp * 9/5) + 32;

           System.out.println(newTemp);

            scanner.close();


        }

}
