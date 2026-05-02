package LIBMS.models;

import java.io.Serializable;

/**
 * Represents an administrator in the library management system.
 * Implements Serializable for data persistence.
 */
public class Admin implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Unique identifier for the admin
    private String id;
    
    // Name of the admin
    private String name;
    
    // Email address of the admin
    private String email;
    
    // Password for the admin account
    private String password;
    
    // Date when the admin was added
    private String dateAdded;

    /**
     * Constructs an Admin with all fields initialized.
     * @param adminId the unique identifier for the admin
     * @param adminName the name of the admin
     * @param adminEmail the email address of the admin
     * @param adminPassword the password for the admin account
     * @param adminDateAdded the date when the admin was added
     */
    public Admin(String adminId, String adminName, String adminEmail, String adminPassword, String adminDateAdded) {
        this.id = adminId;
        this.name = adminName;
        this.email = adminEmail;
        this.password = adminPassword;
        this.dateAdded = adminDateAdded;
    }

    /**
     * Constructs an Admin with name and email only.
     * @param name the name of the admin
     * @param email the email address of the admin
     */
    public Admin(String name, String email) {
        this.name = name;
        this.email = email;
    }

    /**
     * Returns the unique identifier of the admin.
     * @return the admin ID
     */
    public String getAdminId() {
        return id;
    }

    /**
     * Returns the name of the admin.
     * @return the admin name
     */
    public String getAdminName() {
        return name;
    }

    /**
     * Returns the first and middle names of the admin, if available.
     * @return the first and middle names, or just the first name if middle name is not present
     */
    public String getAdminFirstAndMiddleName() {
        String[] parts = name.split(" ");
        if (parts.length >= 3) {
            return parts[0] + " " + parts[1];
        } else {
            return parts[0];
        }
    }

    /**
     * Returns the email address of the admin.
     * @return the admin email
     */
    public String getAdminEmail() {
        return email;
    }

    /**
     * Returns the password for the admin account.
     * @return the admin password
     */
    public String getAdminPassword() {
        return password;
    }

    /**
     * Returns the date when the admin was added.
     * @return the date added
     */
    public String getAdminDateAdded() {
        return dateAdded;
    }
}
