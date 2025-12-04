package repository; // Paketin Adı

import model.Loan; // model paketindeki Loan sınıfı için import
import utility.Database; // utility paketindeki Database sınıfı için import

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoanRepository {
    private BookRepository bookRepo = new BookRepository();

    public boolean borrowBook(int bookId, int studentId, String dateBorrowed) {
        if (bookRepo.isBookOnLoan(bookId)) {
            System.out.println("HATA: Kitap (ID: " + bookId + ") zaten ödünçte.");
            return false;
        }

        Loan loan = new Loan(bookId, studentId, dateBorrowed);
        String sql = "INSERT INTO loans(bookId, studentId, dateBorrowed, dateReturned) VALUES(?, ?, ?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, loan.getBookId());
            pstmt.setInt(2, loan.getStudentId());
            pstmt.setString(3, loan.getDateBorrowed());
            pstmt.setString(4, null);
            pstmt.executeUpdate();
            System.out.println("Kitap başarıyla ödünç verildi.");
            return true;

        } catch (SQLException e) {
            System.err.println("Ödünç verme hatası: " + e.getMessage());
            return false;
        }
    }

    public boolean returnBook(int bookId, String dateReturned) {
        String sql = "UPDATE loans SET dateReturned = ? WHERE bookId = ? AND dateReturned IS NULL";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dateReturned);
            pstmt.setInt(2, bookId);

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Kitap (ID: " + bookId + ") başarıyla geri alındı.");
                return true;
            } else {
                System.out.println("HATA: Kitap (ID: " + bookId + ") ödünçte görünmüyor.");
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Geri teslim alma hatası: " + e.getMessage());
            return false;
        }
    }

    public List<Loan> getAll() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT id, bookId, studentId, dateBorrowed, dateReturned FROM loans";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                loans.add(new Loan(
                        rs.getInt("id"),
                        rs.getInt("bookId"),
                        rs.getInt("studentId"),
                        rs.getString("dateBorrowed"),
                        rs.getString("dateReturned")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Tüm ödünç kayıtlarını getirme hatası: " + e.getMessage());
        }
        return loans;
    }
}