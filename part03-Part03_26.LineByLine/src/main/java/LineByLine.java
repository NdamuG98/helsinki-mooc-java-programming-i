
import java.util.Scanner;

public class LineByLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String string = scanner.nextLine();
        
        while (true) {
            
            if (string.equals("")) {
                return;
            } else {
                String[] wordsInString = string.split(" ");
                
                for (String word: wordsInString) {
                    System.out.println(word);
                }
            }
            
            string = scanner.nextLine();

        }

    }
}
