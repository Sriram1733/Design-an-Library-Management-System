public class Librarian extends User{

    public Librarian(String id, String name, String email) {
        super(id, name, email);
    }

    public void addBook(Library library, Book book) {
        library.addBook(book);
    }

    public void removeBook(Library library, String bookId) {
        library.removeBook(bookId);
    }
}
