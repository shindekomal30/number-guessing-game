import java.util.Scanner;45
import java.util.Random;

public class NumberGuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = true;

        System.out.println("🎮 Welcome to the Number Guessing Game!");

        while (playAgain) {
            int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
            int maxAttempts = 7;
            int attempts = 0;
            boolean hasWon = false;

            System.out.println("\n🔢 I have picked a number between 1 and 100.");
            System.out.println("💡 You have " + maxAttempts + " attempts to guess it!");

            while (attempts < maxAttempts) {
                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println("🎉 Correct! You guessed the number in " + attempts + " attempts.");
                    hasWon = true;
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("📉 Too low!");
                } else {
                    System.out.println("📈 Too high!");
                }
            }

            if (!hasWon) {
                System.out.println("❌ You've used all attempts! The number was: " + numberToGuess);
            }

            System.out.print("\n🔁 Do you want to play again? (yes/no): ");
            sc.nextLine(); // clear the buffer
            String response = sc.nextLine().trim().toLowerCase();

            if (!response.equals("yes")) {
                playAgain = false;
                System.out.println("👋 Thanks for playing! Goodbye.");
            }
        }

        sc.close();
    }
}

