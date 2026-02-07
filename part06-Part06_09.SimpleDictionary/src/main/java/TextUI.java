/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author scott
 */
import java.util.Scanner;

public class TextUI {
    private Scanner scanner;
    private SimpleDictionary dictionary;
    
    public TextUI(Scanner scanner, SimpleDictionary inputDictionary) {
        this.dictionary = inputDictionary;
        this.scanner = scanner;
    }
    
    public void start() {
        while(true) {
            System.out.print("Command: ");
            String command = scanner.nextLine();
            
            if(command.equals("end")) {
                break;
            } else if(command.equals("add")) {
                System.out.println("");
                System.out.print("Word: ");
                String word = this.scanner.nextLine();
                
                System.out.println("");
                System.out.println("Translation: ");
                String translation = this.scanner.nextLine();
                
                this.dictionary.add(word, translation);
                continue;
                
            } else if(command.equals("search")) {
                System.out.println("");
                System.out.print("To be tanslated: ");
                String wordToBeTranslated = this.scanner.nextLine();
                
                System.out.println("");
                if(this.dictionary.translate(wordToBeTranslated) == null) {
                    System.out.println("Word " + wordToBeTranslated + " was not found");
                    continue;
                } 
                System.out.println(this.dictionary.translate(wordToBeTranslated));
                
            }
            
            else {
                System.out.println("Unknown commad");
                continue;
            }
        }
        
        System.out.println("Bye bye!");
    }
    
}
