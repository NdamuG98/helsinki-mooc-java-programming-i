
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int nameLength      = 0;
        String longestName  = "";
        int ageSum          = 0;
        int nameCount       = 0;

        while (true) {
            
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            } else {
                String name = input.split(",")[0];
                int age = Integer.valueOf(input.split(",")[1]);
                
                if (name.length() > nameLength) {
                    longestName = name;
                    nameLength  = name.length(); 
                }
                
                ageSum += age;
                nameCount += 1;
            }
        }
        
        double average = 1.0 * ageSum / nameCount;
        
        System.out.println("Longest name: " + longestName);
        System.out.println("Average of the birth years: " + average);
    }
}
