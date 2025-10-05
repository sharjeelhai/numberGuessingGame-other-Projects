import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        int randomNumber;
        int userGuess;
        int attempts = 0;
        boolean isCorrect = false;
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        randomNumber = random.nextInt(50) + 1;
        System.out.println("Try to guess the number between 1 and 50.\n");

        while (!isCorrect) {
            System.out.print("Enter your guess: ");
            userGuess = input.nextInt();
            attempts++;

            if (userGuess == randomNumber) {
                System.out.println(" Congrats! You guessed the number in " + attempts + " attempts.");
                isCorrect = true;
            } else if (userGuess < randomNumber) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }
        }

        input.close();
    }
}
