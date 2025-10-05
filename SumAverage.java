import java.util.Scanner;

public class SumAverage{
    public static void main(String[] args) {

        int totalNumbers;
        int currentNumber;
        int counter;
        double sum = 0;
        double average;

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter how many numbers you want to input: ");
        totalNumbers = scan.nextInt();

        for (counter = 1; counter <= totalNumbers; counter++) {
            System.out.print("Enter number " + counter + ": ");
            currentNumber = scan.nextInt();
            sum += currentNumber;
        }

        average = sum / totalNumbers;
        System.out.println("\nSum of all numbers: " + sum);
        System.out.println("Average of numbers: " + average);

        scan.close();
    }
}
