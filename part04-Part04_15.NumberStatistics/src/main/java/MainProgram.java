
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // you can write test code here
        // however, remove all unnecessary code when doing the final parts of the exercise

        // In order for the tests to work, the objects must be created in the
        // correct order in the main program. First the object that tracks the total
        // sum, secondly the object that tracks the sum of even numbers, 
        // and lastly the one that tracks the sum of odd numbers!
        
        Statistics overall = new Statistics();
        Statistics even    = new Statistics();
        Statistics odd     = new Statistics();

        System.out.println("Enter numbers:");
        
        while (true) {
            int userEntry = Integer.valueOf(scanner.nextLine());
            
            if (userEntry == -1) {
                break;
            }
            overall.addNumber(userEntry);
            if (userEntry % 2 == 0) {
                even.addNumber(userEntry);
            } else {
                odd.addNumber(userEntry);
            }
            
            
        }
        System.out.println("Sum: " + overall.sum());
        System.out.println("Sum of event numbers: " + even.sum());
        System.out.println("Sum of odd numbers: " + odd.sum());
    }
}
