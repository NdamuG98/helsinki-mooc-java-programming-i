
import java.nio.file.Paths;
import java.util.Scanner;

public class PrintingASpecifiedFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("What file should have its contents printed?");
        String filename = scanner.nextLine();
        
        try (Scanner openFile = new Scanner(Paths.get(filename))) {
            while (openFile.hasNextLine()) {
                System.out.println(openFile.nextLine());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
