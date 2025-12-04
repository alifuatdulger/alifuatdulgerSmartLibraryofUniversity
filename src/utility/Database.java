package utility; // Paketin Adı

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final String URL = "jdbc:sqlite:smartlibrary.db";

    public static Connection connect() {
        Connection conn = null;
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.err.println("Veritabanı bağlantı hatası: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC sürücüsü bulunamadı. Lütfen projenize ekleyin. Hata: " + e.getMessage());
        }
        return conn;
    }

    public static void createTables() {
        String createBooksTable = "CREATE TABLE IF NOT EXISTS books ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "title TEXT NOT NULL,"
                + "author TEXT NOT NULL,"
                + "year INTEGER NOT NULL);";

        String createStudentsTable = "CREATE TABLE IF NOT EXISTS students ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "department TEXT NOT NULL);";

        String createLoansTable = "CREATE TABLE IF NOT EXISTS loans ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "bookId INTEGER NOT NULL,"
                + "studentId INTEGER NOT NULL,"
                + "dateBorrowed TEXT NOT NULL,"
                + "dateReturned TEXT,"
                + "FOREIGN KEY (bookId) REFERENCES books(id),"
                + "FOREIGN KEY (studentId) REFERENCES students(id));";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createBooksTable);
            stmt.execute(createStudentsTable);
            stmt.execute(createLoansTable);
            System.out.println("Veritabanı tabloları oluşturuldu.");

        } catch (SQLException e) {
            System.err.println("Tablo oluşturma hatası: " + e.getMessage());
        }
    }
}