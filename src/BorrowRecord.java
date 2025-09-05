import java.util.Date;

public class BorrowRecord {

    private final String recordId;
    private final String bookId;
    private final String userId;
    private final Date borrowDate;
    private Date returnDate;

    public BorrowRecord(String recordId, String bookId, String userId, Date borrowDate) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.userId = userId;
        this.borrowDate = borrowDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "Record: " + recordId + " | Book: " + bookId + " | User: " + userId +
                " | Borrowed: " + borrowDate + " | Returned: " + returnDate;
    }
}
