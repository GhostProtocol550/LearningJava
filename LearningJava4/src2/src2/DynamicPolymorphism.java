// thanks to BroCode on yt for the tutorials

import java.util.Scanner;

public class DynamicPolymorphism {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Animal animal;

        System.out.println("Would you like a dog or cat? (1 = dog, 2 = cat): ");
        int choice = scanner.nextInt();

        if(choice == 1)
        {
            animal = new Dog();
            animal.speak();
        }
        else if (choice ==  2)
        {
            animal = new Cat();
            animal.speak();
        }

        scanner.close();
    }
}

// Runtime polymorphism = When the method that gets executed is decided
// at runtime based on the actual type of the object.
