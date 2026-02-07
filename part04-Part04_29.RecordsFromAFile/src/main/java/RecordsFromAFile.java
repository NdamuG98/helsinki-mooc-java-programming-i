
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        System.out.println("Name of the file: ");
        Scanner scanner = new Scanner(System.in);
        String filename = scanner.nextLine();
        
        try (Scanner fileScanner = new Scanner(Paths.get(filename))) {
            
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
            
                int year = Integer.valueOf(parts[1]);
            
                if (year != 1) {
                    System.out.println(parts[0] + ", age: " + year + " years");
                } else {
                    System.out.println(parts[0] + ", age: " + year + " year");
                }
                
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
