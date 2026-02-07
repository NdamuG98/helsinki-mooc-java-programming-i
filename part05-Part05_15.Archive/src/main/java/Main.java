
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<Archive> archive = new ArrayList<>();
        
        while (true) {
            System.out.println("Identifier? (empty will stop)");
            String itemId = scanner.nextLine();
            if (itemId.isEmpty()) {
                break;
            }
            
            System.out.println("Name? (empty will stop)");
            String itemName = scanner.nextLine();
            if (itemName.isEmpty()) {
                break;
            }

            Archive item = new Archive(itemId, itemName);
            
            if (archive.contains(item)) {
                continue;
            }
            archive.add(item);
            
        }
        
        System.out.println("==Items==");
        for (Archive item: archive) {
            System.out.println(item);
        }


    }
}
