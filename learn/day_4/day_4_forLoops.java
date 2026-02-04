package learn.day_4;
import java.util.Scanner; 
public class day_4_forLoops {

    public static void main(String[] args) throws InterruptedException {
        //for loop = execute some code a CERTAIN amount of times 

        // for(initialization (declaring a variable); when do you want to stop; the step increment ot decemnet ){
        // int i = 0; loop control or counter  i< 10 (when you want to end); i++ you want to move or not.
        // }

        Scanner scanner = new Scanner(System.in);

        System.out.println("How many seconds to countdown from?");
        
        int start = scanner.nextInt(); 

      for(int i = start; i > 0; i--){
        
        System.out.println(i);
        Thread.sleep(1000);
      }

      System.out.println("YAY");
    }
    
}
