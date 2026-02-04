package learn.day_10;

import java.util.Timer;
import java.util.TimerTask;

public class timerTask {
    public static void main(String[] args) {
        //TImer = Class that schedule tasks at specific times or periodically 
        //useful for: sending notifications, scheduled updats, repeatitve actions 

        //TimerTask = represents the task that will be executed by the Timmer 
        // You will extend the TimerTask class to define yout task 
        // create a subclass of Timertask and override run()


        Timer timer = new Timer(); 
        TimerTask task = new TimerTask(){

            int count = 3; 

            @Override
            public void run() {
               System.out.println("Hello");
               count--;
               if(count <= 0){
                System.out.println("TASK COMPPLETED");
                timer.cancel();
               }
            }
            
        };
        timer.schedule(task, 3000, 1000);
    }
    
}
