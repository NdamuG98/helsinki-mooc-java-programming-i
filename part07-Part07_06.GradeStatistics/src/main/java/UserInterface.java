import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private ArrayList<Integer> points;
    
    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.points = new ArrayList<>();
    }
    
    public ArrayList getPoints() {
        while(true) {
            int point = Integer.valueOf(this.scanner.nextLine());
            
            if(point == -1) {
                break;
            }
            
            if (point < 0 | point > 100) {
                continue;
            }
            
            this.points.add(point);
        }
        
        return this.points;
    }
}
