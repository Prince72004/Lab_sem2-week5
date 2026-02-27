public class Main {
        public static void main(String[] args) {
                // Create books
                Book book1 = new Book(1, "The Secret History", "Donna Tartt",
                                "Thriller", true);

                Book book2 = new Book(2, "Advanced Java", "Jane Smith",
                                "Programming", true);

                book1.displayInfo();

                // Create users
                User user1 = new User(101, "Alice");
                User user2 = new User(102, "Bob");

                System.out.println("------- Alice borrows Book 1 ---------");
                user1.borrowBook(book1);
                user1.displayInfo();

                System.out.println();
                System.out.println();

                System.out.println("-------- Bob tries to borrow Book 1 ----------");
                user2.borrowBook(book1);
                user2.displayInfo();

                System.out.println();
                System.out.println();

                System.out.println("--------- Bob borrows Book 2 and returns it -------------");
                user2.borrowBook(book2);
                user2.returnBook(book2);
                user2.displayInfo();

                System.out.println();
                System.out.println();

                System.out.println("------------- Final Book Status ----------------");
                book1.displayInfo();
                System.out.println();
                book2.displayInfo();

                System.out.println();
                System.out.println();

                // Create a catalog
                Catalog catalog = new Catalog();

                // Add Book 1 to this catalog
                catalog.addBook(book1);
                catalog.displayCatalog();

                System.out.println();
                System.out.println();

                // Add Book 2 to catalog
                catalog.addBook(book2);
                catalog.displayCatalog();

                System.out.println();
                System.out.println();

                // Show only available books in the catalog
                catalog.displayAvailableBooks();

                // Create a specific type of book
                Book book3 = new SpecificType(3, "Fiction Book", "Fiction Author", "Adventure",
                                true, BookType.Fiction);

                Book book4 = new SpecificType(4, "Non-Fiction Book", "Non-Fiction Author", "Self-Help",
                                true, BookType.NonFiction);

                book3.displayInfo();
                System.out.println();
                System.out.println();
                book4.displayInfo();
        }
}