// thanks to BroCode on yt for the tutorials

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exceptions {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try
        {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
        } catch (InputMismatchException e)
        {
            System.out.println("That wasn't a number!");
        } catch (ArithmeticException e)
        {
            System.out.println("YOU CAN'T DIVIDE BY ZERO!");
        }
        catch (Exception e)
        {
            // SAFETY NET
            System.out.println("Something went wrong!");
        }
        finally
        {
            scanner.close();
            System.out.println("This always executes");
        }
    }
}

// Exception = An event that interrupts the normal flow of a program
// (Dividing by zero, file not found, mismatch input type)
// Surround any dangerous code with a try{} block
// - try{}, catch{}, finally{}
