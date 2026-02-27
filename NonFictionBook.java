public class NonFictionBook extends Book {
    public NonFictionBook(int bookId, String title, String author, String genre, boolean availability) {
        super(bookId, title, author, genre, availability);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Non-Fiction");
    }
}
