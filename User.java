
/**
 * Problem 2: User class
 * You need to design a User class to represent library users. The class should
 * include attributes such as user ID, name, and a list to store borrowed books.
 * Implement methods to borrow and return books.
 */

import java.util.ArrayList;
import java.util.List;

public class User {
    // Attributes
    private int userId;
    private String name;
    private List<Book> borrowedBooks;

    // Constructor
    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBorrowedBooks() {
        return new ArrayList<>(borrowedBooks);
    }

    // Setters
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Borrow book
    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            borrowedBooks.add(book);
            book.setAvailability(false);
            System.out.println(name + " borrowed " + book.getTitle());
        } else {
            System.out.println(book.getTitle() + " is not available!");
        }
    }

    // Return book
    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            borrowedBooks.remove(book);
            book.setAvailability(true);
            System.out.println(name + " returned " + book.getTitle());
        } else {
            System.out.println(name + " did not borrow this book!");
        }
    }

    // Display info
    public void displayInfo() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);

        System.out.print("Borrowed books: [ ");
        for (Book book : borrowedBooks) {
            System.out.print(book.getBookId() + " ");
        }
        System.out.print("]");
    }
}
