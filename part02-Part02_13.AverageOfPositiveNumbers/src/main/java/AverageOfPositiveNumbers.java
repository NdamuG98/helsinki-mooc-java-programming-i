
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberAmount = 0;
        int sumOfNumbers = 0;
        
        while (true) {
            System.out.println("Give a number:");
            int number = Integer.valueOf(scanner.nextLine());
            
            if (number == 0) {
                break;
            }
            
            if (number > 0) {
                numberAmount += 1;
                sumOfNumbers += number; 
            }
        }
        
        if (sumOfNumbers == 0) {
            System.out.println("Cannot calculate the average");
        } else {
            double average = 1.0 * sumOfNumbers / numberAmount;
            System.out.println("Average of the numbers: " + average);           
        }

    }
}
