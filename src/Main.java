import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Welcome Message
        System.out.println("=======================================");
        System.out.println("      WELCOME TO NUMBER GUESSING GAME");
        System.out.println("=======================================");
        System.out.println("Rules:");
        System.out.println("1. Computer chooses a number between 1 and 100.");
        System.out.println("2. Select a difficulty level.");
        System.out.println("3. Guess the number within the given chances.");
        System.out.println("4. You'll receive hints after every incorrect guess.");
        System.out.println();

        // Generate random number
        int secretNumber = random.nextInt(100) + 1;

        // Difficulty selection
        System.out.println("Choose Difficulty:");
        System.out.println("1. Easy (10 Chances)");
        System.out.println("2. Medium (7 Chances)");
        System.out.println("3. Hard (5 Chances)");
        System.out.print("Enter your choice (1-3): ");

        int choice = scanner.nextInt();
        int chances;

        switch (choice) {
            case 1:
                chances = 10;
                break;
            case 2:
                chances = 7;
                break;
            case 3:
                chances = 5;
                break;
            default:
                System.out.println("Invalid choice! Defaulting to Medium.");
                chances = 7;
        }

        int attempts = 0;
        boolean guessed = false;

        System.out.println("\nYou have " + chances + " chances to guess the number.");

        while (attempts < chances) {

            System.out.print("\nEnter your guess: ");
            int guess = scanner.nextInt();
            attempts++;

            if (guess == secretNumber) {
                guessed = true;
                System.out.println("\n🎉 Congratulations!");
                System.out.println("You guessed the correct number: " + secretNumber);
                System.out.println("Attempts taken: " + attempts);
                break;
            } else if (guess < secretNumber) {
                System.out.println("Incorrect! The number is GREATER than " + guess + ".");
            } else {
                System.out.println("Incorrect! The number is LESS than " + guess + ".");
            }

            System.out.println("Remaining Chances: " + (chances - attempts));
        }

        if (!guessed) {
            System.out.println("\n❌ Game Over!");
            System.out.println("You've used all your chances.");
            System.out.println("The correct number was: " + secretNumber);
        }

        scanner.close();
    }
}