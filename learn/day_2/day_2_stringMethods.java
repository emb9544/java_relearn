package learn.day_2;

public class day_2_stringMethods {
    
    public static void main(String[] args) {


        String name = "Edilia Bueno";

        int length = name.length(); 
        //this is how you get the LENGTH of a string

        char letter = name.charAt(0); 
        // this is how you get a specific LETTER from a string

        int index = name.indexOf(" "); 
        // this is how you get the INDEX of a specific letter or character in a string
       
        int lastIndex = name.lastIndexOf("e");
        // this is how you get the INDEX of a specific letter or character in a string
        System.out.println(index);
        System.out.println("Length of letter: " + letter);


        name = name.toUpperCase(); 
        name = name.toLowerCase();
        // this is how you change the CASE of a string

        name = name.replace("o", "A");
        // this is how you REPLACE a character or sequence of characters in a string
        // System.out.println(name);

        // if(name.isEmpty()){
        //     System.out.println("You did not enter your name");
        // }
        // else{
        //     System.out.println("Hello " + name + "!");
        // }

        // if(name.contains("")){
        //     System.out.println("Your name contains a space");
        // } else{
        //     System.out.println("Your name does not contain a space");
        // }

        //this is how you check if a string contains a sequence of characters


        if(name.equals("fruit")){
            System.out.println("this cant be your name");
        }
        else{
            System.out.println("Hi! " + name);

        }
        

        



    }
}
