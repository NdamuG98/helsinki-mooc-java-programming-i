import java.util.Scanner;
import java.util.ArrayList;

public class UserInterface {
    private Scanner scanner;
    private ArrayList<Recipe> recipes;
    
    public UserInterface(Scanner userInputScanner, ArrayList<Recipe> recipes) {
        this.scanner = userInputScanner;
        this.recipes = recipes;
    } 
    
    
    public void listCommands() {
        
        System.out.println("Commands: ");
        System.out.println("list - lists the recipes");
        System.out.println("stop - stops the program");
        System.out.println("find name - searches recipes by name");
        System.out.println("find cooking time - searches recipes by cooking time");
        System.out.println("find ingredient - searches recipes by ingredient");
        System.out.println("");
    }
    
    public void startUserInterface() { 
        while(true) {
            System.out.println("Enter command: ");
            String command = this.scanner.nextLine();

            if (command.equals("list")) {
                System.out.println("Recipes:");
                for(Recipe recipe: this.recipes) {
                    recipe.printRecipe();
                }            
            }

            if (command.equals("find name")) {
                System.out.println("Searched word: ");
                String word = this.scanner.nextLine();

                System.out.println("Recipes:");
                for(Recipe recipe: this.recipes) {
                    if(recipe.getName().contains(word)) {
                        recipe.printRecipe();
                    }
                }
            }

            if (command.equals("find cooking time")) {
                System.out.println("Max cooking time: ");
                String cookTime = this.scanner.nextLine();

                System.out.println("Recipes:");
                for(Recipe recipe: this.recipes) {
                    if (recipe.getCookingTime() <= Integer.valueOf(cookTime)) {
                        recipe.printRecipe();
                    }
                }
            }
            
            if (command.equals("find ingredient")) {
                System.out.println("Ingrendient: ");
                String ingredient = this.scanner.nextLine();

                System.out.println("Recipes:");
                for(Recipe recipe: this.recipes) {
                    if (recipe.getIngredients().contains(ingredient)) {
                        recipe.printRecipe();
                    }
                }
            }
                        
            if (command.equals("stop")) {
                return;
            }        
        }
    }
}
        
 

