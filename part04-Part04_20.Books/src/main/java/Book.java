/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author scott
 */
public class Book {
    private String bookTitle;
    private int numberOfPages;
    private int publicationYear;

    public Book(String bookTitle, int numberOfPages, int publicationYear) {
        this.bookTitle = bookTitle;
        this.numberOfPages = numberOfPages;
        this.publicationYear = publicationYear;
    }
    
    public String toString() {
        return this.bookTitle + ", " + this.numberOfPages + " pages, " +
                this.publicationYear;
    }
    
    public String getName() {
        return this.bookTitle;
    }
    
}
