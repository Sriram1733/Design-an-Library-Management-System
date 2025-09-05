import java.util.*;

public class Library {

    private static Library instance;
    private Map<String, Book> books;
    private Map<String, User> users;
    private List<BorrowRecord> records;

    private Library() {
        books = new HashMap<>();
        users = new HashMap<>();
        records = new ArrayList<>();
    }

    public static Library getInstance() {
        if(instance == null) {
            instance = new Library();
        }
        return instance;
    }

    // Add User
    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    // Add book
    public void addBook(Book book) {
        books.put(book.getId(), book);
    }

    // Remove book
    public void removeBook(String bookId) {
        books.remove(bookId);
    }

    // Search book by title
    public List<Book> searchBook(String title) {
        List<Book> results = new ArrayList<>();
        for(Book book : books.values()) {
            if(book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    // Borrow book
    public boolean borrowBook(String userId, String bookId) {
        User user = users.get(userId);
        Book book = books.get(bookId);

        if(user != null && book != null && book.isAvailable()) {
            book.setAvailable(false);
            user.borrowBook(bookId);

            BorrowRecord record = new BorrowRecord(UUID.randomUUID().toString().substring(0,6), bookId, userId, new Date());
            records.add(record);
            return true;
        }
        return false;
    }

    // Return book
    public boolean returnBook(String userId, String bookId) {
        User user = users.get(userId);
        Book book = books.get(bookId);

        if (user != null && book != null && user.getBorrowedBooks().contains(bookId)) {
            book.setAvailable(true);
            user.returnBook(bookId);

            // Update record
            for (BorrowRecord record : records) {
                if (record.toString().contains(bookId) && record.toString().contains(userId)) {
                    record.setReturnDate(new Date());
                    break;
                }
            }
            return true;
        }
        return false;
    }

    // Show all borrow records
    public void showRecords() {
        for (BorrowRecord record : records) {
            System.out.println(record);
        }
    }
}