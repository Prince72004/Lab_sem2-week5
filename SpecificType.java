enum BookType {
    Fiction, NonFiction
}

public class SpecificType extends Book {
    // Attribute
    private BookType type;

    // Parameterized constructor
    public SpecificType(int bookId, String title, String author, String genre, boolean availability, BookType type) {
        super(bookId, title, author, genre, availability);
        this.type = type;
    }

    // Getters
    public BookType getBookType() {
        return type;
    }

    // Setters
    public void setBookType(BookType type) {
        this.type = type;
    }

    // Display info
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + type);
    }
}
