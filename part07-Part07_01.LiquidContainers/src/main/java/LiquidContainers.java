
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int first = 0;
        int second = 0;
        int maxCapacity = 100;

        while (true) {
                System.out.println("First:" + first + "/100");
                System.out.println("Second:" + second + "/100");


            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }

            
            String[] parts = input.split(" ");
            
            String command = parts[0];
            int amount = Integer.valueOf(parts[1]);
            
                           
            // Add amount
            if(command.equals("add")) {
                if (amount < 0) {
                    continue;
                }
                if(first + amount > maxCapacity) {
                    first = maxCapacity;
                } else {
                    first += amount;
                }
                continue;
            }

            if(command.equals("move")) {
                if(amount > first) {
                    amount = first;
                    first = 0;
                }
                
                if(second + amount > maxCapacity) {
                    second = maxCapacity;
                } else {
                    second += amount;
                    first -= amount;
                }
                continue;
            }
            

            if(command.equals("remove")) {
                if(amount > second) {
                    second = 0;
                } else {
                    second -= amount;
                }
            }
            continue;
          
        }
    }

}
