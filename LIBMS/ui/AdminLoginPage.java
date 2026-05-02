package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.models.Admin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminLoginPage extends JFrame {
    private JTextField adminIdField;
    private JPasswordField passwordField;
    private LinkedListStorage storage;

    public AdminLoginPage(LinkedListStorage storage) {
        this.storage = storage;

        setTitle("Admin Login");
        setSize(385, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Admin Login", JLabel.CENTER);
        titleLabel.setBounds(40, 30, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel adminIdLabel = new JLabel("Admin ID:");
        adminIdLabel.setBounds(60, 80, 70, 30);
        adminIdField = new JTextField();
        adminIdField.setBounds(140, 80, 180, 30);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(60, 120, 70, 30);
        passwordField = new JPasswordField();
        passwordField.setBounds(140, 120, 180, 30);

        JButton loginButton = new JButton("Log In");
        loginButton.setBounds(70, 180, 100, 30);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String adminId = adminIdField.getText();
                String password = new String(passwordField.getPassword());
                if (authenticateAdmin(adminId, password)) {
                    Admin admin = findAdmin(adminId);
                    if (admin != null) {
                        JOptionPane.showMessageDialog(null, "Login successful! Welcome " + admin.getAdminFirstAndMiddleName() + "!");
                        new AdminPage(admin, storage).setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Admin not found. Please try again.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Admin ID or Password. Please try again.");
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
        add(adminIdLabel);
        add(adminIdField);
        add(passwordLabel);
        add(passwordField);
        add(loginButton);
        add(cancelButton);

        setVisible(true);
    }

    private boolean authenticateAdmin(String adminId, String password) {
        for (Admin admin : storage.getAdmins()) {
            if (admin.getAdminId().equals(adminId) && admin.getAdminPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    private Admin findAdmin(String adminId) {
        for (Admin admin : storage.getAdmins()) {
            if (admin.getAdminId().equals(adminId)) {
                return admin;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        LinkedListStorage storage = new LinkedListStorage();
        new AdminLoginPage(storage);
    }
}
