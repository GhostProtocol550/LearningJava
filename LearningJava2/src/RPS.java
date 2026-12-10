// thanks to BroCode on yt for the tutorials
import java.util.Random;
import java.util.Scanner;

public class RPS {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        do {
            System.out.print("Enter your move (rock, paper, or scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") &&
                    !playerChoice.equals("paper") &&
                    !playerChoice.equals("scissors"))
            {
                System.out.println("Invalid choice!");
                continue;
            }
            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer choice: " + computerChoice);

            if (playerChoice.equals(computerChoice))
            {
                System.out.println("It's a tie!");
            }
            else if ((playerChoice.equals("rock") && computerChoice.equals("scissors"))
                    || (playerChoice.equals("paper") && computerChoice.equals("rock"))
                    || (playerChoice.equals("scissors") && computerChoice.equals("paper")))
            {
                System.out.println("You win!");
            }
            else
            {
                System.out.println("You lose!");
            }

            System.out.print("Would you like to play again (yes/no)?: ");
            playAgain = scanner.nextLine().toLowerCase();
        }
        while (playAgain.equals("yes"));
        System.out.println("Thanks for playing!");

       scanner.close();
    }
}

// STEPS
// 1. declare variables - done
// 2. get choice from the user - done
// 3. get random choice from the computer - done
// 4. check win conditions - done
// 5. ask to play again
// 6. print goodbye message

