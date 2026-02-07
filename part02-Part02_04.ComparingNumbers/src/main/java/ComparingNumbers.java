
import java.util.Scanner;

public class ComparingNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the first number:");        
        int first = Integer.valueOf(scanner.nextLine());
        
        System.out.println("Enter the second number:");
        int second = Integer.valueOf(scanner.nextLine());
        
        if (first > second) {
            System.out.println(first + " is greater than " + second + ".");
        } else if (first < second) {
            System.out.println(first + " is less than " + second + ".");
        } else {
            System.out.println(first + " is equal to " + second + ".");
        }
        scanner.close();

    }
}
