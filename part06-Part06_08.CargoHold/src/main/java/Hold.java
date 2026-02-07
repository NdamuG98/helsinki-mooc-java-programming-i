import java.util.ArrayList;

public class Hold {
    private int maximumWeight;
    private int totalWeight;
    private ArrayList<Suitcase> suitcases = new ArrayList<>();
    
    public Hold(int maximumHoldWeight) {
        this.maximumWeight = maximumHoldWeight;
        this.totalWeight = 0;
        suitcases = new ArrayList<>();
    }
    
    public void addSuitcase(Suitcase suitcase) {
        this.totalWeight += suitcase.totalWeight();
        
        if(this.totalWeight > this.maximumWeight) {
            this.totalWeight -= suitcase.totalWeight();
            return;
        }
        
        suitcases.add(suitcase);
        
    }
    
    public String toString() {
        
        if (this.suitcases.size() == 0) {
            return "no suitcases (" + this.totalWeight + " kg)";
        }
        
        if (this.suitcases.size() == 1) {
            return this.suitcases.size() + " suitcases (" + this.totalWeight + " kg)";
        }
        
        return this.suitcases.size() + " suitcases (" + this.totalWeight + " kg)";
    }
    
    public void printItems() {
        for(Suitcase suitcase: this.suitcases) {
            suitcase.printItems();
        }
    }

}
