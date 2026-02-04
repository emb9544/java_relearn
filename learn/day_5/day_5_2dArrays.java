package learn.day_5;

public class day_5_2dArrays {
    public static void main(String[] args) {

        //2D Arrays = an array where each element is an array 
        // useful for storing a matrix of data 

        char [][]telephone = {  {'1', '2', '3'}, 
                                {'4', '5', '6'},
                                {'7', '8', '9'},
                                {'*', '0', '#'}
  

        };
            for(char[] row: telephone){
                for(char number: row){
                    System.out.println(number + " ");
                }
                System.out.println();
            }
        
    }//main
}
