
/**
 * Problem 3: Catalog Class
 * You need to design a Catalog class to represent the library catalog. The class should
 * use collections (e.g., ArrayList) to store a collection of books. Implement methods
 * to add books to the catalog, display available books, and update book status.
 */

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private List<Book> books;

    // Constructor
    public Catalog() {
        books = new ArrayList<>();
    }

    // Add a book
    public void addBook(Book book) {
        books.add(book);
    }

    // Display all books
    public void displayCatalog() {
        System.out.println("Catalog: [");

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);

            System.out.print(
                    "Book ID: " + b.getBookId() +
                            ", Title: " + b.getTitle() +
                            ", Author: " + b.getAuthor() +
                            ", Genre: " + b.getGenre() +
                            ", Available: " + b.isAvailable());

            if (i < books.size() - 1) {
                System.out.print(", ");
            }

            System.out.println();
        }

        System.out.println("]");
    }

    // Display only available books
    public void displayAvailableBooks() {
        System.out.println("Available Books: ");

        for (Book b : books) {
            if (b.isAvailable()) {
                b.displayInfo();
                System.out.println();
            }
        }
    }

    // Update book status
    public void updateBookStatus(int bookId, boolean status) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                b.setAvailability(status);
                return;
            }
        }

        System.out.println("Book not found!");
    }
}
