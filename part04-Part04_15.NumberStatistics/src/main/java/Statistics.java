
public class Statistics {
    private int numberCount;
    private int sum;
    
    public Statistics() {
        this.numberCount = 0; 
    }
    
    public void addNumber(int number) {
        this.sum += number;
        this.numberCount += 1;
    }
    
    public int getCount () {
        return this.numberCount;
    }
    
    public int sum() {
        return this.sum;
    }
    
    public double average() {
        if (numberCount == 0) {
            return 0;
        }
        return 1.0 * this.sum / this.numberCount;
    }
}
