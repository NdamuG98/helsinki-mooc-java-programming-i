
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            String userInput = scanner.nextLine();
            
            if (userInput.trim().isEmpty()) {
                return;
            } else {
                String[] wordsInUserInput = userInput.split(" ");
                
                for (String word: wordsInUserInput) {
                    if (word.contains("av")) {
                        System.out.println(word);
                    }
                }
            }
        }


    }
}
