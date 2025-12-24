import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_ATTEMPTS = 5;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int roundsPlayed = 0;
        int roundsWon = 0;
        char playAgain;

        System.out.println("===================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("===================================");

        do {
            roundsPlayed++;
            int secretNumber = random.nextInt(MAX) + MIN;
            int attemptsLeft = MAX_ATTEMPTS;
            boolean isGuessed = false;

            System.out.println("\nRound " + roundsPlayed);
            System.out.println("Guess the number between " + MIN + " and " + MAX);
            System.out.println("You have " + MAX_ATTEMPTS + " attempts");

            while (attemptsLeft > 0) {

                System.out.print("Enter your guess: ");
                int guess = scanner.nextInt();
                if (guess == secretNumber) {
                    System.out.println("Correct! You guessed the number.");
                    isGuessed = true;
                    roundsWon++;
                    break;
                } else if (guess > secretNumber) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

                attemptsLeft--;
                System.out.println("Attempts remaining: " + attemptsLeft);
            }

            if (!isGuessed) {
                System.out.println("You failed to guess the number.");
                System.out.println("The correct number was: " + secretNumber);
            }

     
            System.out.println("\n Score Summary");
            System.out.println("Rounds Played: " + roundsPlayed);
            System.out.println("Rounds Won   : " + roundsWon);


            System.out.print("\nDo you want to play another round? (y/n): ");
            playAgain = scanner.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("\n===================================");
        System.out.println("        GAME OVER");
        System.out.println("Final Score: " + roundsWon + " / " + roundsPlayed);
        System.out.println("Thank you for playing!");
        System.out.println("===================================");

        scanner.close();
    }
}
