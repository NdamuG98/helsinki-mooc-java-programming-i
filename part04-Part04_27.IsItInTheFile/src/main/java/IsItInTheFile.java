
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.ArrayList;

public class IsItInTheFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String searchedFor = scanner.nextLine();
        
        int count = 0;
        
        try (Scanner openFile = new Scanner(Paths.get(file))) {
            while (openFile.hasNextLine()) {
                String line = openFile.nextLine();
                if (line.contains(searchedFor)) {
                    System.out.println("Found!");
                    count += 1;
                    break;
                }    
            }
            
            if (count == 0) {
                System.out.println("Not found!");
            }
            
            
        } catch (Exception e) {
            System.out.println("Reading the file " + searchedFor + " failed.");
        }

    }
}
