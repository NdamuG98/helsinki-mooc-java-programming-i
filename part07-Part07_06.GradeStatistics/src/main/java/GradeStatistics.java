import java.util.ArrayList;

public class GradeStatistics {
    private ArrayList<Integer> points;
    private int numberOfParticipants;
    private int numberOfPass;
    private int[] gradeDistribution;
    
    public GradeStatistics(ArrayList pointsList) {
        this.points = pointsList;
        this.numberOfParticipants = this.points.size();
        this.numberOfPass = 0;
        this.gradeDistribution = new int[6];
        
    }
    
    public String getAllPointAverage() {
        int sum = 0;
        for (int point: this.points) {
            sum += point;
        }
        double average = 1.0 * sum / this.numberOfParticipants;
        return "" + average;
    }
    
    public String getPassPointAverage() {
        int sum = 0;
        
        for (int point: this.points) {
            
            if(point >=50) {
                sum += point;
                this.numberOfPass++;
            }
        }
        
        if(this.numberOfPass == 0) {
            return "-";
        }
        
        double average = 1.0 * sum / this.numberOfPass;
        
        return "" + average;
    }
    
    public double getPassPercentage() {
        return 100.0 * this.numberOfPass / this.numberOfParticipants;
    }
    
    public void gradeDistribution() {
        for(int point: this.points) {
            if(point < 50) {
                this.gradeDistribution[0] += 1;
                continue;
            }
             
            if(point < 60) {
                this.gradeDistribution[1] += 1;
                continue;
            }
             
            if(point < 70) {
                this.gradeDistribution[2] += 1;
                continue;
            }
             
            if(point < 80) {
                this.gradeDistribution[3] += 1;
                continue;
            }
             
            if(point < 90) {
                this.gradeDistribution[4] += 1;
                continue;
            }
             
            if(point >= 90) {
                this.gradeDistribution[5] += 1;
                continue;
            }
             
        }
    }
    
    public void printGradeDistribution() {
        gradeDistribution();
        System.out.println("Grade distribution:");
        for(int i = this.gradeDistribution.length - 1; i >= 0; i--) {
            System.out.print(i + ": ");
            printStars(this.gradeDistribution[i]);
        }
    }
    
    public void printStars(int numberOfStars) {
        for(int i = 0; i < numberOfStars; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }
}
