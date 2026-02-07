

public class Bird {
    private String name;
    private String nameInLatin;
    private int numberOfObservations;
    
    public Bird(String name, String nameInLatin) {
        this.name = name;
        this.nameInLatin = nameInLatin;
        this.numberOfObservations = 0;
    }
    
    public void birdObserved() {
        this.numberOfObservations++;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void printBird () {
        System.out.println(this.name + "(" + this.nameInLatin +
                "): " + this.numberOfObservations + " observations");
    }
}
