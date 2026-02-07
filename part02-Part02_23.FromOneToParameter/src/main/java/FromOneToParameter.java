
import java.util.Scanner;

public class FromOneToParameter {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
//        int number = Integer.valueOf(scanner.nextLine());
        printUntilNumber(2);

    }
    
    public static void printUntilNumber(int toNumber) {
        
        for (int i = 1; i <= toNumber; i++ ) {
            System.out.println(i);
        }
    }

}
