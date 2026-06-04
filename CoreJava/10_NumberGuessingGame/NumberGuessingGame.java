import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int numberToGuess = random.nextInt(100) + 1; // 1 to 100
        int numberOfAttempts = 0;
        boolean hasGuessedCorrectly = false;
        
        System.out.println("=== Number Guessing Game ===");
        System.out.println("I have generated a random number between 1 and 100. Try to guess it!");
        
        while (!hasGuessedCorrectly) {
            System.out.print("Enter your guess: ");
            if (scanner.hasNextInt()) {
                int userGuess = scanner.nextInt();
                numberOfAttempts++;
                
                if (userGuess < 1 || userGuess > 100) {
                    System.out.println("Your guess is out of range! Please guess a number between 1 and 100.");
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else if (userGuess > numberToGuess) {
                    System.out.println("Too high! Try again.");
                } else {
                    hasGuessedCorrectly = true;
                    System.out.println("Congratulations! You guessed the number " + numberToGuess + " correctly.");
                    System.out.println("It took you " + numberOfAttempts + " attempts.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next(); // Clear the invalid input
            }
        }
        
        scanner.close();
    }
}
