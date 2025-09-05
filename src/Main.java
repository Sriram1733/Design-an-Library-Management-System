public class Main {
    public static void main(String[] args) {
        System.out.println("Design an Library Management System!!");
        System.out.println("----------------------------------------------------------------------------");

        Library library = Library.getInstance();

        // Create Librarian
        Librarian librarian = new Librarian("L1", "Admin", "admin@lib.com");

        // Add books
        librarian.addBook(library, new Book("B1", "Clean Code", "Robert C. Martin", "Programming"));
        librarian.addBook(library, new Book("B2", "Effective Java", "Joshua Bloch", "Programming"));

        // Create users
        User user1 = new User("U1", "Alice", "alice@gmail.com");
        library.addUser(user1);

        // Search book
        System.out.println("Search Results: " + library.searchBook("Java"));

        // Borrow book
        if(library.borrowBook("U1", "B2")) {
            System.out.println("Alice borrowed Effective Java.");
        }

        // Return book
        if (library.returnBook("U1", "B2")) {
            System.out.println("Alice returned Effective Java.");
        }

        // Show borrow history
        library.showRecords();
    }
}