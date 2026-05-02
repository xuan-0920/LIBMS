package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Student;
import LIBMS.services.BookService;
import LIBMS.services.UserService;

import javax.swing.*;
import java.awt.*;

public class StudentPage extends JFrame {
    private Student student;
    private LinkedListStorage storage;
    private RequestQueue requestQueue;

    public StudentPage(Student student, LinkedListStorage storage, RequestQueue requestQueue) {
        this.student = student;
        this.storage = storage;
        this.requestQueue = requestQueue;
        initComponents();
    }

    // New constructor to initialize StudentPage with studentID
    public StudentPage(LinkedListStorage storage, RequestQueue requestQueue, String studentId) {
        this.storage = storage;
        this.requestQueue = requestQueue;
        this.student = storage.getStudents().stream()
                            .filter(s -> s.getStudentId().equals(studentId))
                            .findFirst()
                            .orElse(null);
        if (this.student == null) {
            throw new IllegalArgumentException("Invalid student ID: " + studentId);
        }
        initComponents();
    }

    private void initComponents() {
        setTitle("Student Page");
        setSize(375, 335);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Page Title
        JLabel titleLabel = new JLabel("Student Page", JLabel.CENTER);
        titleLabel.setBounds(29, 30, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        // Welcome Message
        JLabel welcomeLabel = new JLabel("Hello, " + student.getStudentFirstAndMiddleName() + "! What would you like to do today?");
        welcomeLabel.setBounds(40, 60, 300, 30);
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        add(welcomeLabel);

        JButton borrowBooksButton = new JButton("Borrow Books");
        borrowBooksButton.setBounds(80, 110, 200, 30);
        borrowBooksButton.addActionListener(e -> {
            UserService userService = new UserService(storage);
            BookService bookService = new BookService(storage);
            new BorrowBookPage(bookService, userService, requestQueue, storage, student.getStudentId()).setVisible(true); // Pass student ID
        });
        add(borrowBooksButton);

        JButton viewRequestedBorrowedBooksButton = new JButton("View Requested/Borrowed Books");
        viewRequestedBorrowedBooksButton.setBounds(80, 160, 200, 30);
        viewRequestedBorrowedBooksButton.addActionListener(e -> new RequestedBorrowedBookList(storage, requestQueue, student.getStudentId()).setVisible(true));
        add(viewRequestedBorrowedBooksButton);

        JButton logOutButton = new JButton("Log Out");
        logOutButton.setBounds(80, 210, 200, 30);
        logOutButton.addActionListener(e -> {
            new MainPage(storage).setVisible(true);
            dispose();
        });
        add(logOutButton);

        setVisible(true);
    }

    public static void main(String[] args) {
        LinkedListStorage storage = new LinkedListStorage();
        RequestQueue requestQueue = new RequestQueue(); // Initialize requestQueue
        Student student = storage.getStudents().getFirst();
        new StudentPage(student, storage, requestQueue); // Pass requestQueue
    }
}
