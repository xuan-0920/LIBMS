package LIBMS.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a request in the library management system.
 * Implements Serializable for data persistence.
 */
public class Request implements Serializable {
    private static final long serialVersionUID = 1L;

    // Unique identifier for the request
    private String requestId;
    
    // Student who made the request
    private Student student;
    
    // Book being requested
    private Book book;
    
    // Date when the request was made
    private Date requestDate;
    
    // Indicates if the request has been fulfilled
    private boolean fulfilled;
    
    // Status of the request (e.g., Requested, Fulfilled)
    private String status;
    
    // Date when the book was issued (if fulfilled)
    private Date issueDate;
    
    // Date by which the book is due to be returned
    private Date dueDate;

    // Static list to hold all requests
    private static List<Request> requests = new ArrayList<>();

    /**
     * Constructs a Request with the given details.
     * @param requestId unique identifier for the request
     * @param student student making the request
     * @param book book being requested
     * @param requestDate date of the request
     */
    public Request(String requestId, Student student, Book book, Date requestDate) {
        this.requestId = requestId;
        this.student = student;
        this.book = book;
        this.requestDate = requestDate;
        this.fulfilled = false; // Initially set to false
        this.status = "Requested"; // Default status
    }

    // Getters and Setters

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public boolean isFulfilled() {
        return fulfilled;
    }

    public void setFulfilled(boolean fulfilled) {
        this.fulfilled = fulfilled;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    // Method to get the borrow status
    public String getRequestBorrowStatus() {
        return status;
    }

    // Method to set the borrow status
    public void setRequestBorrowStatus(String status) {
        this.status = status;
    }

    // Converts Request object to a string representation
    @Override
    public String toString() {
        return "Request{" +
                "requestId='" + requestId + '\'' +
                ", student=" + student +
                ", book=" + book +
                ", requestDate=" + requestDate +
                ", fulfilled=" + fulfilled +
                ", status='" + status + '\'' +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
                '}';
    }

    // Static methods for managing the requests list

    /**
     * Retrieves all requests.
     * @return list of all requests
     */
    public static List<Request> getAllRequests() {
        return requests;
    }

    /**
     * Finds a request by its ID.
     * @param requestId ID of the request
     * @return the request with the given ID, or null if not found
     */
    public static Request findRequestById(String requestId) {
        for (Request request : requests) {
            if (request.getRequestId().equals(requestId)) {
                return request;
            }
        }
        return null;
    }

    /**
     * Updates an existing request in the list.
     * @param updatedRequest the updated request
     */
    public static void updateRequest(Request updatedRequest) {
        for (int i = 0; i < requests.size(); i++) {
            if (requests.get(i).getRequestId().equals(updatedRequest.getRequestId())) {
                requests.set(i, updatedRequest);
                return;
            }
        }
    }

    /**
     * Adds a new request to the list.
     * @param newRequest the new request to add
     */
    public static void addRequest(Request newRequest) {
        requests.add(newRequest);
    }

    /**
     * Generates the next request ID based on the current size of the requests list.
     * @return the next request ID
     */
    public static String getNextRequestId() {
        return "REQ" + (requests.size() + 1);
    }
}
