import java.util.ArrayList;

public class Recipe {
    
    private String name;
    private int cookingTime;
    private ArrayList<String> ingredients; 
    
    public Recipe(String recipeName, int recipeCookingTime, 
            ArrayList<String> recipeIngredients) {
        
        this.name = recipeName;
        this.cookingTime = recipeCookingTime;
        this.ingredients = recipeIngredients;
    }
    
    public void printRecipe() {
        System.out.println(this.name + ", cooking time: " + this.cookingTime);
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getCookingTime () {
        return this.cookingTime;
    }
    
    public ArrayList<String> getIngredients() {
        return this.ingredients;
    }
}
