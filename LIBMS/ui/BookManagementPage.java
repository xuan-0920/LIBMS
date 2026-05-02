package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Admin;
import LIBMS.models.Librarian;
import LIBMS.services.BookService;
import LIBMS.services.RequestService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookManagementPage extends JFrame {
    private Object user; // This will hold either Librarian or Admin
    private LinkedListStorage storage;
    private BookService bookService; // Assuming you have a BookService class
    private RequestService requestService; // Assuming you have a RequestService class

    public BookManagementPage(Object user, LinkedListStorage storage, BookService bookService, RequestService requestService) {
        this.user = user;
        this.storage = storage;
        this.bookService = bookService;
        this.requestService = requestService;
        initComponents();
    }

    private void initComponents() {
        setTitle("Book Management Page");
        setSize(375, 331);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Page Title
        JLabel titleLabel = new JLabel("Book Management Page", JLabel.CENTER);
        titleLabel.setBounds(31, 30, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 15));
        add(titleLabel);

        // Welcome Message
        String welcomeMessage;
        if (user instanceof Librarian) {
            Librarian librarian = (Librarian) user;
            welcomeMessage = "Hello, " + librarian.getLibrarianFirstAndMiddleName() + "! What would you like to do today?";
        } else if (user instanceof Admin) {
            Admin admin = (Admin) user;
            welcomeMessage = "Hello, " + admin.getAdminFirstAndMiddleName() + "! What would you like to do today?";
        } else {
            welcomeMessage = "Hello! What would you like to do today?";
        }

        JLabel welcomeLabel = new JLabel(welcomeMessage);
        welcomeLabel.setBounds(44, 60, 300, 30);
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        add(welcomeLabel);

        JButton addDeleteBooksButton = new JButton("Add/Delete Books");
        addDeleteBooksButton.setBounds(80, 110, 200, 30);
        addDeleteBooksButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookList(storage).setVisible(true);
            }
        });
        add(addDeleteBooksButton);

        JButton issueReturnBooksButton = new JButton("Issue/Return Books");
        issueReturnBooksButton.setBounds(80, 160, 200, 30);
        issueReturnBooksButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new IssueReturnBookPage(bookService, requestService).setVisible(true);
            }
        });
        add(issueReturnBooksButton);

        JButton logOutButton = new JButton("Log Out");
        logOutButton.setBounds(80, 210, 200, 30);
        logOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MainPage(storage).setVisible(true);
                dispose();
            }
        });
        add(logOutButton);

        setVisible(true);
    }

    public static void main(String[] args) {
        Admin admin = new Admin("Jonathan", "password");
        LinkedListStorage storage = new LinkedListStorage();
        BookService bookService = new BookService(storage); // Instantiate BookService
        RequestQueue requestQueue = new RequestQueue(); // Instantiate RequestQueue
        RequestService requestService = new RequestService(requestQueue, storage); // Instantiate RequestService
        new BookManagementPage(admin, storage, bookService, requestService);
    }
}
