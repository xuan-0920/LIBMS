package LIBMS.models;

import java.io.Serializable;

/**
 * Represents a librarian in the library management system.
 * Implements Serializable for data persistence.
 */
public class Librarian implements Serializable {
    private static final long serialVersionUID = 1L;

    // Unique identifier for the librarian
    private String id;
    
    // Name of the librarian
    private String name;
    
    // Email of the librarian
    private String email;
    
    // Password for the librarian's account
    private String password;
    
    // Date when the librarian was added to the system
    private String dateAdded;

    /**
     * Constructs a Librarian with the given details.
     * @param librarianId unique identifier for the librarian
     * @param librarianName name of the librarian
     * @param librarianEmail email of the librarian
     * @param librarianPassword password of the librarian
     * @param librarianDateAdded date when the librarian was added
     */
    public Librarian(String librarianId, String librarianName, String librarianEmail, String librarianPassword, String librarianDateAdded) {
        this.id = librarianId;
        this.name = librarianName;
        this.email = librarianEmail;
        this.password = librarianPassword;
        this.dateAdded = librarianDateAdded;
    }

    // Getters and setters for the fields

    public String getLibrarianId() {
        return id;
    }

    public void setLibrarianId(String librarianId) {
        this.id = librarianId;
    }

    public String getLibrarianName() {
        return name;
    }

    public void setLibrarianName(String librarianName) {
        this.name = librarianName;
    }

    /**
     * Gets the first and middle names of the librarian.
     * Assumes that the name has at least a first name and possibly a middle name.
     * @return a string containing the first and middle names, if available
     */
    public String getLibrarianFirstAndMiddleName() {
        String[] parts = name.split(" ");
        if (parts.length >= 3) {
            return parts[0] + " " + parts[1];
        } else {
            return parts[0];
        }
    }

    public String getLibrarianEmail() {
        return email;
    }

    public void setLibrarianEmail(String email) {
        this.email = email;
    }

    public String getLibrarianPassword() {
        return password;
    }

    public void setLibrarianPassword(String password) {
        this.password = password;
    }

    public String getLibrarianDateAdded() {
        return dateAdded;
    }

    public void setLibrarianDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }
}
