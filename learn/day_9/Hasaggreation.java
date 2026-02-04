package learn.day_9;

import javax.sound.sampled.SourceDataLine;

public class Hasaggreation {
    public static void main(String[] args) {
        
        //aggregation = represents a "has - a" relationship between objects
        // one object contains another object as part of its structure, 
        // but the contained object/s can exist independently

        Book book1 = new Book("The Fellowship of Rings", 53); 
        Book book2 = new Book("Two Towers", 200); 
        Book book3 = new Book("Many", 456); 

       

        Book[] books = {book1, book2, book3};

        //this is where aggreation comes in 

        Library library = new Library("POUGH", 2011, books);
        library.displayInfo();
        
        
    }
}
