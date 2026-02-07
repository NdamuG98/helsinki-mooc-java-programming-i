
import java.util.Scanner;
import java.util.ArrayList;

public class UserInterface {
    private Scanner scanner;
    private ArrayList<Bird> birdDatabase;
    private ArrayList<String> birdFamilies;
    
    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.birdDatabase = new ArrayList<>();
    }
    
    public void intializeUI() {

        while(true) {
            System.out.println("?");
            String command = this.scanner.nextLine();
            
            if(command.equals("Add")) {
                System.out.println("Name: ");                
                String name = this.scanner.nextLine();
                
                System.out.println("Name In Latin: ");
                String nameInLatin = this.scanner.nextLine();
                
                this.birdDatabase.add(new Bird(name, nameInLatin));
                continue;
            }
            
            if(command.equals("All")) {
                for(Bird bird: this.birdDatabase) {
                    bird.printBird();
                }
                continue;
            }

            if(command.equals("One")) {
                System.out.println("Bird? ");
                String birdName = this.scanner.nextLine();
                
                for(Bird bird: this.birdDatabase) {
                    if (bird.getName().equals(birdName)) {
                        bird.printBird();
                    }
                }
                continue;
            }
            
            if(command.equals("Observation")) {
                System.out.println("Bird? ");
                String birdName = this.scanner.nextLine();

                for(Bird bird: this.birdDatabase) {
                    if (bird.getName().equals(birdName)) {
                        bird.birdObserved();
                        continue;
                    } else {
                        System.out.println("Not a bird!");
                        continue;
                    }
                }                
            }
            
            if(command.equals("Quit")) {
                return;
            }
            
        }
    }
}
