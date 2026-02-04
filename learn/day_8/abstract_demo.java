package learn.day_8;

public class abstract_demo { 
    public static void main(String[] args) {
        // abstract = used to define abstract classes and methods 
        // Abstraction is the process of hiding implementation details 
        // and showing daily  only the essential features; 
        //abstract classes CAN NOT be instantiated directly 
        // Can contain 'abstract' methods (which must be implemented)
        //can contain "concrete" methods" which are inherited 


         //abstract classes CAN NOT be instantiated directly 

         Circle circle = new Circle(3);
         Triangle triangle = new Triangle(4, 5); 
         Rectangle rect = new Rectangle(6, 7); 

         System.out.println(circle.area());
         System.out.println(triangle.area());
         System.out.println(rect.area());

    }
    
}
