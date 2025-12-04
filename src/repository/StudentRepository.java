package repository; // Paketin Adı

import model.Student; // model paketindeki Student sınıfı için import
import utility.Database; // utility paketindeki Database sınıfı için import

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    public void add(Student student) {
        String sql = "INSERT INTO students(name, department) VALUES(?, ?)";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getDepartment());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Öğrenci ekleme hatası: " + e.getMessage());
        }
    }

    public Student getById(int id) {
        String sql = "SELECT id, name, department FROM students WHERE id = ?";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department")
                );
            }
        } catch (SQLException e) {
            System.err.println("Öğrenci ID ile getirme hatası: " + e.getMessage());
        }
        return null;
    }

    public List<Student> getAll() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT id, name, department FROM students";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Tüm öğrencileri getirme hatası: " + e.getMessage());
        }
        return students;
    }
}