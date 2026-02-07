
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("File: ");
        String file = scan.nextLine();
        
        System.out.println("Team: ");
        String team = scan.nextLine();
        
        int gamesPlayed = 0;
        int wins = 0;
        int losses = 0;
        
        try (Scanner fileScanner = new Scanner(Paths.get(file))) {
            
            while(fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                
                String[] gameDetails = line.split(",");
                
                if (gameDetails[0].equals(team) | gameDetails[1].equals(team)) {
                    gamesPlayed += 1;
                }
                
                int score1 = Integer.valueOf(gameDetails[2]);
                int score2 = Integer.valueOf(gameDetails[3]);
                
                
                if ((gameDetails[0].equals(team) & (score1 > score2)) |
                        (gameDetails[1].equals(team) & (score2 > score1))) {
                    wins += 1;
                } else if ((gameDetails[0].equals(team) & (score1 < score2)) |
                        (gameDetails[1].equals(team) & (score2 < score1))) {
                    losses += 1;
                }
            }
            System.out.println("Games: " + gamesPlayed);
            System.out.println("Wins: " + wins);
            System.out.println("Losses: " + losses);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        

    }

}
