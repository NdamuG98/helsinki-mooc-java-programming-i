import java.util.ArrayList;

public class Suitcase {
    // has items list and a maximum weight it can carry
    private int maximumWeight;
    private ArrayList<Item> items;
    private int totalWeight;
    
    // constructor - recieves the maximum weight allowed as parameter
    public Suitcase(int maximumWeightAllowed) {
        this.maximumWeight = maximumWeightAllowed;
        this.items = new ArrayList<>();
        this.totalWeight = 0;
    }
    
    // method to add item to the suitcase. returns nothing;
    // don't add if total weight exceedes var(maximumWeight)
    public void addItem(Item item) {
        
        this.totalWeight += item.getWeight();
        if (this.totalWeight > this.maximumWeight) {
            this.totalWeight -= item.getWeight();
            return;
        }
        items.add(item);        
    }
    
    // Object string representation -> "var(x) items (var(y) kg)"
    public String toString() {
        
        if (this.items.size() == 0) {
            return "no items (" + this.totalWeight + " kg)";
        }
        
        if (this.items.size() == 1) {
            return this.items.size() + " item (" + this.totalWeight + " kg)";
        }
        
        return this.items.size() + " items (" + this.totalWeight + " kg)";
    }
    
    public void printItems() {
        
        for(Item item: this.items) {
            System.out.println(item);
        }
        
    }
    
    public int totalWeight() {
        int weight = this.totalWeight;
        return weight;
    }
    
    public Item heaviestItem() {
        if (this.items.isEmpty()) {
            return null;
        }
        
        Item heaviest = this.items.get(0);
        
        for(Item item: this.items) {
            if(item.getWeight() > heaviest.getWeight()) {
                heaviest = item;
            }
        }
        
        return heaviest;
    }
    
}
