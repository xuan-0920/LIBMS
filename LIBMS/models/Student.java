package LIBMS.models;

import java.io.Serializable;

/**
 * Represents a student in the library management system.
 * Implements Serializable for data persistence.
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    // Unique identifier for the student
    private String id;
    
    // Name of the student
    private String name;
    
    // Email address of the student
    private String email;
    
    // Password for the student account
    private String password;
    
    // Date when the student record was added
    private String dateAdded;

    /**
     * Constructs a Student with the given details.
     * @param studentId unique identifier for the student
     * @param studentName name of the student
     * @param studentEmail email address of the student
     * @param password password for the student account
     * @param dateAdded date when the student record was added
     */
    public Student(String studentId, String studentName, String studentEmail, String password, String dateAdded) {
        this.id = studentId;
        this.name = studentName;
        this.email = studentEmail;
        this.password = password;
        this.dateAdded = dateAdded;
    }

    // Getters and Setters

    public String getStudentId() {
        return id;
    }

    public void setStudentId(String studentId) {
        this.id = studentId;
    }

    public String getStudentName() {
        return name;
    }

    public void setStudentName(String studentName) {
        this.name = studentName;
    }

    /**
     * Returns the first and middle name of the student.
     * Assumes that the name is in the format "First Middle Last".
     * @return the first and middle names, or just the first name if there is no middle name
     */
    public String getStudentFirstAndMiddleName() {
        String[] parts = name.split(" ");
        if (parts.length >= 3) {
            return parts[0] + " " + parts[1];
        } else {
            return parts[0];
        }
    }

    public String getStudentEmail() {
        return email;
    }

    public void setStudentEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStudentDateAdded() {
        return dateAdded;
    }

    public void setStudentDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }
}
