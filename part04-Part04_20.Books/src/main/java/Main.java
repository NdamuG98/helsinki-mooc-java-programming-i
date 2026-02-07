import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        // implement here the program that allows the user to enter 
        // book information and to examine them
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> bookList = new ArrayList<>();
        
        while(true) {
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.println("");
            
            if (title.isEmpty()) {
                break;
            }
            
            System.out.print("Pages: ");
            int numberOfPages = Integer.valueOf(scanner.nextLine());
            System.out.println("");
            
            System.out.print("Publication Year: ");
            int publicationYear = Integer.valueOf(scanner.nextLine());
            System.out.println("");
            
            bookList.add(new Book(title, numberOfPages, publicationYear));
        }
        
        System.out.print("What information will be printed? ");
        String infoToBePrinted = scanner.nextLine();
        
        
        for (Book book: bookList) {
            if (infoToBePrinted.equals("everything")) {
                System.out.println(book);
            } else if (infoToBePrinted.equals("name")) {
                System.out.println(book.getName());
            }
        }
        

    }
}
