package LIBMS.services;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.models.Admin;
import LIBMS.models.Book;
import LIBMS.models.Librarian;
import LIBMS.models.Student;

import java.util.LinkedList;

public class UserService {
    private LinkedListStorage storage;

    public UserService(LinkedListStorage storage) {
        this.storage = storage;
    }

    public LinkedList<Admin> getAllAdmins() {
        return storage.getAdmins();
    }

    public LinkedList<Librarian> getAllLibrarians() {
        return storage.getLibrarians();
    }

    public LinkedList<Student> getAllStudents() {
        return storage.getStudents();
    }

    public LinkedList<Book> getAllBooks() {
        return storage.getAllBooks();
    }

    public Admin findAdminById(String adminId) {
        for (Admin admin : storage.getAdmins()) {
            if (admin.getAdminId().equals(adminId)) {
                return admin;
            }
        }
        return null;
    }

    public Librarian findLibrarianById(String librarianId) {
        for (Librarian librarian : storage.getLibrarians()) {
            if (librarian.getLibrarianId().equals(librarianId)) {
                return librarian;
            }
        }
        return null;
    }

    public Student findStudentById(String studentId) {
        for (Student student : storage.getStudents()) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    public Book findBookById(String bookId) {
        return storage.findBookById(bookId);
    }

    public Admin authenticateAdmin(String adminId, String password) {
        Admin admin = findAdminById(adminId);
        if (admin != null && admin.getAdminPassword().equals(password)) {
            return admin;
        }
        return null;
    }

    public Student authenticateStudent(String studentId, String password) {
        Student student = findStudentById(studentId);
        if (student != null && student.getPassword().equals(password)) {
            return student;
        }
        return null;
    }

    public void addAdmin(Admin admin) {
        storage.getAdmins().add(admin);
    }

    public void addLibrarian(Librarian librarian) {
        storage.getLibrarians().add(librarian);
    }

    public void addStudent(Student student) {
        storage.getStudents().add(student);
    }

    public void updateAdmin(Admin admin) {
        LinkedList<Admin> admins = storage.getAdmins();
        for (int i = 0; i < admins.size(); i++) {
            if (admins.get(i).getAdminId().equals(admin.getAdminId())) {
                admins.set(i, admin);
                break;
            }
        }
    }

    public void updateLibrarian(Librarian librarian) {
        LinkedList<Librarian> librarians = storage.getLibrarians();
        for (int i = 0; i < librarians.size(); i++) {
            if (librarians.get(i).getLibrarianId().equals(librarian.getLibrarianId())) {
                librarians.set(i, librarian);
                break;
            }
        }
    }

    public void updateStudent(Student student) {
        LinkedList<Student> students = storage.getStudents();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(student.getStudentId())) {
                students.set(i, student);
                break;
            }
        }
    }

    public void updateAllStudents(LinkedList<Student> updatedStudents) {
        storage.getStudents().clear();
        storage.getStudents().addAll(updatedStudents);
    }

    public void updateAllLibrarians(LinkedList<Librarian> updatedLibrarians) {
        storage.getLibrarians().clear();
        storage.getLibrarians().addAll(updatedLibrarians);
    }

    public void updateAllBooks(LinkedList<Book> updatedBooks) {
        storage.updateBooks(updatedBooks);
    }

    public void removeAdmin(String adminId) {
        LinkedList<Admin> admins = storage.getAdmins();
        admins.removeIf(admin -> admin.getAdminId().equals(adminId));
    }

    public void removeLibrarian(String librarianId) {
        LinkedList<Librarian> librarians = storage.getLibrarians();
        librarians.removeIf(librarian -> librarian.getLibrarianId().equals(librarianId));
    }

    public void removeStudent(String studentId) {
        LinkedList<Student> students = storage.getStudents();
        students.removeIf(student -> student.getStudentId().equals(studentId));
    }

    public void clearStudents() {
        storage.getStudents().clear();
    }
}
