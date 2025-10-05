import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        int number;
        int multiplier;
        int result;
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter a number to generate its multiplication table: ");
        number = userInput.nextInt();

        System.out.println("\nMultiplication Table of " + number+ ":");
        for (multiplier = 1; multiplier <= 10; multiplier++) {
          result = number * multiplier;
            System.out.println(number + " x " + multiplier + " = " + result);
        }
        userInput.close();
    }
}
