// thanks to BroCode on yt for the tutorials

public class Constructors {
    public static void main(String[] args) {
        Student student1 = new Student("Kevin", 16, 4.00);
        Student student2 = new Student("Daniel", 16, 3.96);
        Student student3 = new Student("Tyren", 15, 1.01);

        student1.study();
        student2.study();
        student3.study();

    }
}

// constructor = a special method to initialize objects
// - can pass arguments to constructor
// - can set up initial values
