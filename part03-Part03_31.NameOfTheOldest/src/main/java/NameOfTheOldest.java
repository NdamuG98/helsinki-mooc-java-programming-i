
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String oldestPerson = "";
        int oldestAge = 0;
        
        while (true) {
            
            String input = scanner.nextLine();
            
            if (input.equals("")) {
                break;
            } else {
                
                int age = Integer.valueOf(input.split(",")[1]);
                if (age > oldestAge) {
                    oldestAge = age;
                    oldestPerson = input.split(",")[0];
                }
                
            }
                    
        }
        
        System.out.println("Name of the oldest: " + oldestPerson);

    }
}
