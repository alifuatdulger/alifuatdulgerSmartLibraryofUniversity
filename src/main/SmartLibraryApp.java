package main;


import model.Book;
import model.Student;
import model.Loan;


import repository.BookRepository;
import repository.StudentRepository;
import repository.LoanRepository;


import utility.Database;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class SmartLibraryApp {
    private static Scanner scanner = new Scanner(System.in);
    private static BookRepository bookRepo = new BookRepository();
    private static StudentRepository studentRepo = new StudentRepository();
    private static LoanRepository loanRepo = new LoanRepository();

    public static void main(String[] args) {
        Database.createTables();
        addInitialBooks();

        int choice = -1;
        while (choice != 8) {
            showMenu();
            try {
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                    handleChoice(choice);
                } else {
                    System.out.println("HATA: Geçersiz giriş. Lütfen bir sayı girin.");
                    scanner.nextLine();
                    choice = -1;
                }
            } catch (InputMismatchException e) {
                System.out.println("HATA: Geçersiz giriş formatı. Lütfen sayı giriniz.");
                scanner.nextLine();
                choice = -1;
            }
        }
        System.out.println("SmartLibrary Uygulaması kapatılıyor.");
    }

    private static void showMenu() {
        System.out.println("\n===== KÜTÜPHANE YÖNETİM SİSTEMİ =====");
        System.out.println("1. Kitap Ekle");
        System.out.println("2. Tüm Kitapları Listele");
        System.out.println("3. Öğrenci Ekle");
        System.out.println("4. Tüm Öğrencileri Listele");
        System.out.println("5. Kitap Ödünç Ver");
        System.out.println("6. Kitap Geri Al");
        System.out.println("7. Ödünç Kayıtlarını Listele");
        System.out.println("8. Çıkış");
        System.out.print("Seçiminiz: ");
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addBook();
                break;
            case 2:
                listBooks();
                break;
            case 3:
                addStudent();
                break;
            case 4:
                listStudents();
                break;
            case 5:
                borrowBook();
                break;
            case 6:
                returnBook();
                break;
            case 7:
                listLoans();
                break;
            case 8:
                break;
            default:
                System.out.println("Geçersiz seçim. Lütfen menüden bir numara girin.");
        }
    }

    private static void addInitialBooks() {
        if (bookRepo.getAll().isEmpty()) {
            bookRepo.add(new Book("Sefiller", "Victor Hugo", 1862));
            bookRepo.add(new Book("Suç ve Ceza", "Fyodor Dostoyevski", 1866));
            bookRepo.add(new Book("Kürk Mantolu Madonna", "Sabahattin Ali", 1943));
            System.out.println("Başlangıç kitapları başarıyla eklendi.");
        }
        if (studentRepo.getAll().isEmpty()) {
            studentRepo.add(new Student("Ali Yılmaz", "Bilgisayar Mühendisliği"));
            studentRepo.add(new Student("Ayşe Demir", "Edebiyat"));
            System.out.println("Başlangıç öğrencileri başarıyla eklendi.");
        }
    }

    private static void addBook() {
        System.out.println("\n--- Kitap Ekle ---");
        System.out.print("Başlık: ");
        String title = scanner.nextLine();
        System.out.print("Yazar: ");
        String author = scanner.nextLine();
        try {
            System.out.print("Yayın Yılı: ");
            int year = scanner.nextInt();
            scanner.nextLine();

            Book book = new Book(title, author, year);
            bookRepo.add(book);
            System.out.println("Kitap başarıyla eklendi.");
        } catch (InputMismatchException e) {
            System.out.println("HATA: Yayın Yılı sayı olmalıdır.");
            scanner.nextLine();
        }
    }

    private static void listBooks() {
        System.out.println("\n--- Kitap Listesi ---");
        List<Book> books = bookRepo.getAll();
        if (books.isEmpty()) {
            System.out.println("Kayıtlı kitap bulunmamaktadır.");
            return;
        }
        books.forEach(System.out::println);
    }

    private static void addStudent() {
        System.out.println("\n--- Öğrenci Ekle ---");
        System.out.print("İsim: ");
        String name = scanner.nextLine();
        System.out.print("Bölüm: ");
        String department = scanner.nextLine();

        Student student = new Student(name, department);
        studentRepo.add(student);
        System.out.println("Öğrenci başarıyla eklendi.");
    }

    private static void listStudents() {
        System.out.println("\n--- Öğrenci Listesi ---");
        List<Student> students = studentRepo.getAll();
        if (students.isEmpty()) {
            System.out.println("Kayıtlı öğrenci bulunmamaktadır.");
            return;
        }
        students.forEach(System.out::println);
    }

    private static void borrowBook() {
        try {
            System.out.print("Ödünç Verilecek Kitap ID: ");
            int bookId = scanner.nextInt();
            System.out.print("Ödünç Alan Öğrenci ID: ");
            int studentId = scanner.nextInt();
            scanner.nextLine();

            if (studentRepo.getById(studentId) == null) {
                System.out.println("HATA: Öğrenci ID " + studentId + " bulunamadı.");
                return;
            }
            if (bookRepo.getById(bookId) == null) {
                System.out.println("HATA: Kitap ID " + bookId + " bulunamadı.");
                return;
            }

            String dateBorrowed = LocalDate.now().toString();
            loanRepo.borrowBook(bookId, studentId, dateBorrowed);

        } catch (InputMismatchException e) {
            System.out.println("HATA: ID girişleri sayı olmalıdır.");
            scanner.nextLine();
        }
    }

    private static void listLoans() {
        System.out.println("\n--- Ödünç Listesi ---");
        List<Loan> loans = loanRepo.getAll();
        if (loans.isEmpty()) {
            System.out.println("Kayıtlı ödünç işlemi bulunmamaktadır.");
            return;
        }
        loans.forEach(System.out::println);
    }

    private static void returnBook() {
        try {
            System.out.print("Geri Alınacak Kitap ID: ");
            int bookId = scanner.nextInt();
            scanner.nextLine();

            String dateReturned = LocalDate.now().toString();
            loanRepo.returnBook(bookId, dateReturned);
        } catch (InputMismatchException e) {
            System.out.println("HATA: Kitap ID sayı olmalıdır.");
            scanner.nextLine();
        }
    }
}