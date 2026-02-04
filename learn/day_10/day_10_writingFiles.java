package learn.day_10;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
public class day_10_writingFiles {
    public static void main(String[] args) {
        
        try(FileWriter writer = new FileWriter("test.txt")) {
            writer.write("i like pizza");
            System.out.println("file has been written");

        } catch(FileNotFoundException e){
            System.out.println("Could not locate the file");

        }
        catch(IOException e){
            System.out.println("Could not write the file");
        }


    }
    
}
