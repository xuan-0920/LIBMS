package LIBMS.ui;

import javax.swing.*;
import java.awt.*; 
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import LIBMS.dataStructures.LinkedListStorage;

public class MainPage extends JFrame {
    private JButton adminLoginButton;
    private JButton librarianLoginButton;
    private JButton studentLoginButton;

    public MainPage(LinkedListStorage storage) 
    {
        setTitle("UCSI Library Management System");
        setSize(400, 295);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("UCSI Library Management System", JLabel.CENTER);
        titleLabel.setBounds(45, 30, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        adminLoginButton = new JButton("Admin Login");
        adminLoginButton.setBounds(130, 80, 130, 30);
        adminLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AdminLoginPage(storage);
                dispose();
            }
        });

        librarianLoginButton = new JButton("Librarian Login");
        librarianLoginButton.setBounds(130, 130, 130, 30);
        librarianLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new LibrarianLoginPage(storage);
                dispose();
            }
        });

        studentLoginButton = new JButton("Student Login");
        studentLoginButton.setBounds(130, 180, 130, 30);
        studentLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new StudentLoginPage(storage);
                dispose();
            }
        });

        setLayout(null);
        add(titleLabel);
        add(adminLoginButton);
        add(librarianLoginButton);
        add(studentLoginButton);

        setVisible(true);
    }
}
