
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Write your program here -- consider breaking the program into 
        // multiple classes.
        
        System.out.println("Enter point totals, -1 stops:");
        ArrayList<Integer> pointsList = new UserInterface(scanner).getPoints();
        
        GradeStatistics gradeOne = new GradeStatistics(pointsList);
        
        System.out.println("Point average (all): " 
                + gradeOne.getAllPointAverage());
        
        System.out.println("Point average (passing): " 
                + gradeOne.getPassPointAverage());
        
        System.out.println("Pass percentage: " + gradeOne.getPassPercentage());
        
        gradeOne.printGradeDistribution();


    }
}
