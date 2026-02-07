
import java.util.Scanner;
import java.util.ArrayList;

public class UserInterface {
    private TodoList todoList;
    private Scanner scanner;
    
    public UserInterface(TodoList toDoList, Scanner scan) {
        this.todoList = toDoList;
        this.scanner = scan;
    }
    
    public void start() {
        // starts the user interface
        while(true) {
            System.out.print("Command: ");
            String command = this.scanner.nextLine();
            System.out.println("");
            
            // command 1: stop. stops the execution of the loop (get out of start)
            if (command.equals("stop")) {
                break;
            }
            // command 2: add. ask for next task to be added. Once entered, 
                        //it should be added to the todo list
            if(command.equals("add")) {
                System.out.print("To add: ");
                String toAdd = this.scanner.nextLine();
                this.todoList.add(toAdd);
                System.out.println("");
                continue;
            }
            // command 3: list. print all the tasks on the to-do list
            if(command.equals("list")) {
                this.todoList.print();
                continue;
            }
            // command 4: remove. ask the user for id to be removed. 
            //                    once entered, remove the tasks
            if (command.equals("remove")) {
                System.out.print("Which one is removed? ");
                int index = Integer.valueOf(this.scanner.nextLine());
                this.todoList.remove(index);
                System.out.println("");
            }
            
            
        }
        
        
        
        
        
    }
}
