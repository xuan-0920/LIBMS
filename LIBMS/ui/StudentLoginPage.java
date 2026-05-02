package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentLoginPage extends JFrame 
{
    private JTextField studentIdField;
    private JPasswordField passwordField;
    private LinkedListStorage storage;

    public StudentLoginPage(LinkedListStorage storage) 
    {
        this.storage = storage;

        setTitle("Student Login");
        setSize(385, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Student Login", JLabel.CENTER);
        titleLabel.setBounds(40, 30, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel studentIdLabel = new JLabel("Student ID:");
        studentIdLabel.setBounds(60, 80, 70, 30);
        studentIdField = new JTextField();
        studentIdField.setBounds(140, 80, 180, 30);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(60, 120, 70, 30);
        passwordField = new JPasswordField();
        passwordField.setBounds(140, 120, 180, 30);

        JButton loginButton = new JButton("Log In");
        loginButton.setBounds(70, 180, 100, 30);
        loginButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                String studentId = studentIdField.getText();
                String password = new String(passwordField.getPassword());
                if (authenticateStudent(studentId, password)) 
                {
                    Student student = findStudent(studentId);
                    if (student != null) 
                    {
                        JOptionPane.showMessageDialog(null, "Login successful! Welcome " + student.getStudentFirstAndMiddleName() + "!");
                        new StudentPage(student, storage, new RequestQueue()).setVisible(true);
                        dispose();
                    } 
                    else 
                    {
                        JOptionPane.showMessageDialog(null, "Student not found. Please try again.");
                    }
                } 
                else 
                {
                    JOptionPane.showMessageDialog(null, "Incorrect Student ID or Password. Please try again.");
                }
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(200, 180, 100, 30);
        cancelButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                new MainPage(storage).setVisible(true);
                dispose();
            }
        });

        setLayout(null);
        add(titleLabel);
        add(studentIdLabel);
        add(studentIdField);
        add(passwordLabel);
        add(passwordField);
        add(loginButton);
        add(cancelButton);

        setVisible(true);
    }

    private boolean authenticateStudent(String studentId, String password)
    {
        for (Student student : storage.getStudents()) 
        {
            if (student.getStudentId().equals(studentId) && student.getPassword().equals(password)) 
            {
                return true;
            }
        }
        return false;
    }

    private Student findStudent(String studentId) 
    {
        for (Student student : storage.getStudents()) 
        {
            if (student.getStudentId().equals(studentId)) 
            {
                return student;
            }
        }
        return null;
    }

    public static void main(String[] args) 
    {
        LinkedListStorage storage = new LinkedListStorage();
        new StudentLoginPage(storage);
    }
}
