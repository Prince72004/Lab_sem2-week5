/***
 * Problem 1: Book Class
 * You need to design a Book class to represent individual books in the library. 
 * The class should include attributes such as book ID, title, author, genre and
 * availability status. Implement appropriate methods, including getters and setters.
 */

public class Book {
    // Attributes
    private int bookId;
    private String title;
    private String author;
    private String genre;
    private boolean availability;

    // Constructor
    public Book(int bookId, String title, String author, String genre, boolean availability) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.availability = availability;
    }

    // Getters
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return availability; }

    // Setters
    public void setBookId(int bookId) { this.bookId = bookId; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setAvailability(boolean availability) { this.availability = availability; }

    // Display function
    public void displayInfo() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("Available: " + availability);
    }
}