
import java.util.ArrayList;

public class TodoList {
    private ArrayList<String> todoList;
    
    public TodoList() {
        todoList = new ArrayList<>();
    }
    
    public void add(String task) {
        //add the task passed as a paramter to the todo list
        this.todoList.add(task);
    }
    
    public void print() {
        // print the exercises (index + 1 is used)
        int i = 0;
        
        for(String task: this.todoList) {
            System.out.print(i + 1 + ": " + task);
            System.out.println("");
            i++;
        }
    }
    
    public void remove(int number) {
        // remove the task associated with the given number (number - 1)
        this.todoList.remove(number - 1);
    }
}
