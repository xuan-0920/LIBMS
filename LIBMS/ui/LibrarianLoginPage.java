package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Librarian;
import LIBMS.services.BookService;
import LIBMS.services.RequestService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LibrarianLoginPage extends JFrame {
    private JTextField librarianIdField;
    private JPasswordField passwordField;
    private LinkedListStorage storage;
    private BookService bookService;
    private RequestService requestService;

    public LibrarianLoginPage(LinkedListStorage storage) {
        this.storage = storage;
        // Initialize services
        this.bookService = new BookService(storage);
        RequestQueue requestQueue = new RequestQueue(); // Instantiate RequestQueue
        this.requestService = new RequestService(requestQueue, storage); // Instantiate RequestService

        setTitle("Librarian Login");
        setSize(385, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Librarian Login", JLabel.CENTER);
        titleLabel.setBounds(40, 30, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel librarianIdLabel = new JLabel("Librarian ID:");
        librarianIdLabel.setBounds(60, 80, 80, 30);
        librarianIdField = new JTextField();
        librarianIdField.setBounds(140, 80, 180, 30);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(60, 120, 70, 30);
        passwordField = new JPasswordField();
        passwordField.setBounds(140, 120, 180, 30);

        JButton loginButton = new JButton("Log In");
        loginButton.setBounds(70, 180, 100, 30);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String librarianId = librarianIdField.getText();
                String password = new String(passwordField.getPassword());
                if (authenticateLibrarian(librarianId, password)) {
                    Librarian librarian = findLibrarian(librarianId);
                    if (librarian != null) {
                        JOptionPane.showMessageDialog(null, "Login successful! Welcome " + librarian.getLibrarianFirstAndMiddleName() + "!");
                        new BookManagementPage(librarian, storage, bookService, requestService).setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Librarian not found. Please try again.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Librarian ID or Password. Please try again.");
                }
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(200, 180, 100, 30);
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new MainPage(storage).setVisible(true);
                dispose();
            }
        });

        setLayout(null);
        add(titleLabel);
        add(librarianIdLabel);
        add(librarianIdField);
        add(passwordLabel);
        add(passwordField);
        add(loginButton);
        add(cancelButton);

        setVisible(true);
    }

    private boolean authenticateLibrarian(String librarianId, String password) {
        for (Librarian librarian : storage.getLibrarians()) {
            if (librarian.getLibrarianId().equals(librarianId) && librarian.getLibrarianPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    private Librarian findLibrarian(String librarianId) {
        for (Librarian librarian : storage.getLibrarians()) {
            if (librarian.getLibrarianId().equals(librarianId)) {
                return librarian;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        LinkedListStorage storage = new LinkedListStorage();
        new LibrarianLoginPage(storage);
    }
}
