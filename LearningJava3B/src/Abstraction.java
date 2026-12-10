// thanks to BroCode on yt for the tutorials

public class Abstraction {
    public static void main(String[] args){

        Triangle triangle = new Triangle(5, 3);
        Circle circle = new Circle(4);
        Rectangle rectangle = new Rectangle(10, 2.5);


        System.out.println("The circle's area is: " + circle.area() + " square units");
        System.out.println("The rectangle's area is: " + rectangle.area() + " square units");
        System.out.println("The triangle's area is: " + triangle.area() + " square units");




    }
}

// abstract = Used to define abstract classes and methods.
// - Abstraction is the process of hiding implementation details
// - and showing only the essential features.
// - Abstract classes CAN'T be instantiated directly.
// - Can contain 'abstract' methods (which must be implemented)
// - Can contain 'concrete' methods (which are inherited)
