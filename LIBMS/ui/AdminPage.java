package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.services.BookService;
import LIBMS.services.RequestService;
import LIBMS.models.Admin;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminPage extends JFrame {
    private Admin admin;
    private LinkedListStorage storage;

    public AdminPage(Admin admin, LinkedListStorage storage) {
        this.admin = admin;
        this.storage = storage;
        initComponents();
    }

    private void initComponents() {
        setTitle("Admin Page");
        setSize(375, 375);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Page Title
        JLabel titleLabel = new JLabel("Admin Page", JLabel.CENTER);
        titleLabel.setBounds(29, 30, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        // Welcome Message
        JLabel welcomeLabel = new JLabel("Hello, " + admin.getAdminFirstAndMiddleName() + "! What would you like to do today?");
        welcomeLabel.setBounds(40, 60, 300, 30);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(welcomeLabel);

        JButton manageLibrariansButton = new JButton("Manage Librarians");
        manageLibrariansButton.setBounds(80, 110, 200, 30);
        manageLibrariansButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LibrarianManagementPage(admin, storage).setVisible(true);
                dispose();
            }
        });
        add(manageLibrariansButton);

        JButton manageStudentsButton = new JButton("Manage Students");
        manageStudentsButton.setBounds(80, 160, 200, 30);
        manageStudentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new StudentManagementPage(admin, storage).setVisible(true);
                dispose();
            }
        });
        add(manageStudentsButton);

        JButton manageBooksButton = new JButton("Manage Books");
        manageBooksButton.setBounds(80, 210, 200, 30);
        manageBooksButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Assuming BookService and RequestService are available or created in another part of your application
                BookService bookService = new BookService(storage);
                RequestQueue requestQueue = new RequestQueue(); // Instantiate RequestQueue
                RequestService requestService = new RequestService(requestQueue, storage); // Instantiate RequestService
                new BookManagementPage(admin, storage, bookService, requestService).setVisible(true);
                dispose();
            }
        });
        add(manageBooksButton);

        JButton logOutButton = new JButton("Log Out");
        logOutButton.setBounds(80, 260, 200, 30);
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
        LinkedListStorage storage = new LinkedListStorage();
        Admin admin = storage.getAdmins().getFirst(); // Assuming there's at least one admin
        new AdminPage(admin, storage);
    }
}
