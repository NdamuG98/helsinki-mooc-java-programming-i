/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author scott
 */
public class Item {
    // to instantiate objects to represent different iterms
    private String name;
    private int weight;
    
    // constructor takes name and weight of the item as parameters
    public Item(String itemName, int itemWeight) {
        this.name = itemName;
        this.weight = itemWeight;
    }
    
    // name and weight getters
    public String getName() {
        return this.name;
    }
    
    public int getWeight() {
        return this.weight;
    }
    
    // toString method: "var name (var weight kg)"
    public String toString() {
        return this.name + " (" + this.weight + " kg)";
    }
    
    
}
