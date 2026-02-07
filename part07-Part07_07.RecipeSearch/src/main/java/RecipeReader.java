import java.util.ArrayList;
import java.util.Scanner;

public class RecipeReader {
    private Scanner recipeFileScanner;
    private ArrayList<Recipe> recipeList;
    
    
    public RecipeReader(Scanner fileScanner) {
        this.recipeFileScanner = fileScanner;
        this.recipeList = new ArrayList<>();
    }
    
    public ArrayList<Recipe> readRecipes() {
        int rowCounter = 0;
        String name = "";
        int cookingTime = 0;
        ArrayList<String> ingredients = new ArrayList<>();
        
        while (this.recipeFileScanner.hasNextLine()) {
            String row = recipeFileScanner.nextLine();
            
            if (rowCounter == 0) {
                name = row;
                rowCounter++;
                continue;
            }
            
            if(rowCounter == 1) {
                cookingTime = Integer.valueOf(row);
                rowCounter++;
                continue;
            }
            
            if(row.isBlank()) {
                System.out.println("");
                this.recipeList.add(new Recipe(name, cookingTime, ingredients));
                
                rowCounter = 0;
                name = "";
                cookingTime = 0;
                ingredients = new ArrayList<>();
                
                continue;
            } else{
            ingredients.add(row);
            rowCounter++;                
            }
        }
        // After the while loop
        if (!ingredients.isEmpty()) {
            this.recipeList.add(new Recipe(name, cookingTime, ingredients));
        }

        
        return this.recipeList;
    }
    
        
}
