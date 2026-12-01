import java.io.StreamCorruptedException;
import java.util.Scanner;

// thanks to BroCode on yt for the tutorials
public class QuizGame {
    public static void main(String[] args)
    {
        // JAVA QUIZ GAME
        String[] questions = {"What is the main function of a router?",
                                "Which part of the computer is considered the brain?",
                                "What year was Clovis High School originally founded?",
                                "Who created calculus?",
                                "Who is known as the 'father of the computer'?",
                                "What was the first programming language?",
                                "What is unit of absolute temperature?"};

        String[][] options = {{"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing passwords"},
                                {"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                                {"1. 1899", "2. 1910", "3. 1900", "4. 1923"},
                                {"1. Leonard Euler", "2. Isaac Newton", "3. Daniel Emerson", "4. René Descartes"},
                                {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"},
                                {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"},
                                {"1. Kelvin (K)", "2. Fahrenheit (ºF)", "3. Celsius (ºC)", "4. Réaumur (°Ré)"}};

        int[] answers = {3, 1, 1, 2, 4, 3, 1};
        int score = 0;
        int guess;
        Scanner scanner = new Scanner(System.in);

        System.out.println("******************************");
        System.out.println("Welcome to the Java Quiz Game!");
        System.out.println("******************************");

        for(int i = 0; i < questions.length; i++)
        {
            System.out.println(questions[i]);
            for(String option : options[i])
            {
                System.out.println(option);
            }
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if(guess == answers[i])
            {
                System.out.println("********");
                System.out.println("Correct!");
                System.out.println("********");
                score++;
            }
            else
            {
                System.out.println("******");
                System.out.println("Wrong!");
                System.out.println("******");
            }
        }
        System.out.println("You got " + score + " out of 7 questions right!");
        scanner.close();
    }
}

// display final score
