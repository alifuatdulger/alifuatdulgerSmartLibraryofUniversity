package model;

public class Loan {
    private int id;
    private int bookId;
    private int studentId;
    private String dateBorrowed;
    private String dateReturned;

    public Loan(int id, int bookId, int studentId, String dateBorrowed, String dateReturned) {
        this.id = id;
        this.bookId = bookId;
        this.studentId = studentId;
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = dateReturned;
    }

    public Loan(int bookId, int studentId, String dateBorrowed) {
        this.bookId = bookId;
        this.studentId = studentId;
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = null;
    }
    
    public int getId() { return id; }
    public int getBookId() { return bookId; }
    public int getStudentId() { return studentId; }
    public String getDateBorrowed() { return dateBorrowed; }
    public String getDateReturned() { return dateReturned; }
    public void setDateReturned(String dateReturned) { this.dateReturned = dateReturned; }

    @Override
    public String toString() {
        String status = (dateReturned == null) ? " (Ödünçte)" : " (İade Edildi)";
        return "ID: " + id + ", Kitap ID: " + bookId + ", Öğrenci ID: " + studentId +
                ", Veriliş Tarihi: " + dateBorrowed +
                ((dateReturned != null) ? (", İade Tarihi: " + dateReturned) : "") + status;
    }
}