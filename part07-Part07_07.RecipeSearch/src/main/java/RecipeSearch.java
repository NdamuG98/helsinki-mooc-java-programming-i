import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Paths;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // User is prompted for a filename gives the file name....
        System.out.println("File to read: ");
        String filename = scanner.nextLine();
        
        // the file conents are read into a list of Recipes
        ArrayList<Recipe> recipes;
        
        try (Scanner fileScanner = new Scanner(Paths.get(filename))) {
            RecipeReader recipeReader = new RecipeReader(fileScanner);
            recipes = recipeReader.readRecipes();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            recipes = null;
        }
        
        UserInterface userInterface = new UserInterface(scanner, recipes);
        userInterface.listCommands();
        userInterface.startUserInterface();
        
    }
}