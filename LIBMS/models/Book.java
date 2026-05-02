package LIBMS.models;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a book in the library management system.
 * Implements Serializable for data persistence.
 */
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    // Unique identifier for the book
    private String bookId;
    
    // International Standard Book Number
    private String isbn;
    
    // Title of the book
    private String title;
    
    // Authors of the book
    private String authors;
    
    // Publisher of the book
    private String publisher;
    
    // Publication date of the book
    private String publicationDate;
    
    // Categories or genres the book belongs to
    private String categories;
    
    // ID of the student who borrowed the book
    private String studentId;
    
    // Name of the student who borrowed the book
    private String studentName;
    
    // Issue date of the book
    private Date issueDate;
    
    // Due date for returning the book
    private Date dueDate;
    
    // Availability status of the book
    private String availability;
    
    // Status of the borrow request
    private String requestBorrowStatus;

    // ID of the borrower (if applicable)
    private String borrowerId;
    
    // Name of the borrower (if applicable)
    private String borrowerName;

    // ID of the request associated with this book
    private String requestId;  // New field

    // Date when the request was made
    private Date requestDate; // New field for request date

    // Date format for issueDate and dueDate
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * Constructs a Book with essential details.
     * @param bookId unique identifier for the book
     * @param isbn International Standard Book Number
     * @param title title of the book
     * @param authors authors of the book
     * @param publisher publisher of the book
     * @param publicationDate publication date of the book
     * @param categories categories or genres of the book
     */
    public Book(String bookId, String isbn, String title, String authors, String publisher, String publicationDate, String categories) {
        this.bookId = bookId;
        this.isbn = isbn;
        this.title = title;
        this.authors = authors;
        this.publisher = publisher;
        this.publicationDate = publicationDate;
        this.categories = categories;
        this.availability = "Available"; // Default availability
        this.requestBorrowStatus = "N/A"; // Default status
    }

    // Getters and Setters for the fields

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthors() {
        return authors;
    }

    public void setAuthors(String authors) {
        this.authors = authors;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getCategories() {
        return categories;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getRequestBorrowStatus() {
        return requestBorrowStatus;
    }

    public void setRequestBorrowStatus(String requestBorrowStatus) {
        this.requestBorrowStatus = requestBorrowStatus;
    }

    // New getters and setters for borrowing

    public String getBorrowerId() {
        return borrowerId;
    }

    public void setBorrowerId(String borrowerId) {
        this.borrowerId = borrowerId;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    // Convert issueDate and dueDate to Strings for displaying
    public String getIssueDateAsString() {
        return issueDate != null ? DATE_FORMAT.format(issueDate) : "";
    }

    public String getDueDateAsString() {
        return dueDate != null ? DATE_FORMAT.format(dueDate) : "";
    }

    // Set issueDate and dueDate from Strings
    public void setIssueDateFromString(String issueDateStr) {
        try {
            this.issueDate = DATE_FORMAT.parse(issueDateStr);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public void setDueDateFromString(String dueDateStr) {
        try {
            this.dueDate = DATE_FORMAT.parse(dueDateStr);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    // Check if the book is available
    public boolean isBookAvailable() {
        return "Available".equalsIgnoreCase(availability);
    }

    // Return the book and reset related fields
    public void returnBook() {
        this.availability = "Available";
        this.requestBorrowStatus = "Returned";
        this.studentId = "";
        this.studentName = "";
        this.issueDate = null;
        this.dueDate = null;
        this.borrowerId = ""; // Reset borrowerId
        this.borrowerName = ""; // Reset borrowerName
        this.requestId = ""; // Reset requestId
        this.requestDate = null; // Reset requestDate
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId='" + bookId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", authors='" + authors + '\'' +
                ", publisher='" + publisher + '\'' +
                ", publicationDate='" + publicationDate + '\'' +
                ", categories='" + categories + '\'' +
                ", studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
                ", availability='" + availability + '\'' +
                ", requestBorrowStatus='" + requestBorrowStatus + '\'' +
                ", borrowerId='" + borrowerId + '\'' +
                ", borrowerName='" + borrowerName + '\'' +
                ", requestId='" + requestId + '\'' +  // Include requestId in toString
                ", requestDate=" + requestDate + // Include requestDate in toString
                '}';
    }
}
