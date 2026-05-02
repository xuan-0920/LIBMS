package LIBMS.services;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Book;
import LIBMS.models.Request;
import LIBMS.models.Student;

import java.util.Date;
import java.util.logging.Logger;
import java.util.logging.Level;

public class RequestService {
    private static final Logger LOGGER = Logger.getLogger(RequestService.class.getName());
    private final RequestQueue requestQueue;
    private final LinkedListStorage storage;
    private final BookService bookService;

    public RequestService(RequestQueue requestQueue, LinkedListStorage storage) {
        this.requestQueue = requestQueue;
        this.storage = storage;
        this.bookService = new BookService(storage);
        initializeQueue();
    }

    private void initializeQueue() {
        for (Request request : storage.getAllRequests()) {
            if ("Requested".equals(request.getStatus())) {
                requestQueue.enqueue(request);
            }
        }
    }

    public boolean approveRequest(String requestId, String bookId, String studentId) {
        LOGGER.info("Attempting to approve request: " + requestId);
        try {
            Request request = requestQueue.findRequestById(requestId);
            if (request == null || !"Requested".equals(request.getStatus())) {
                LOGGER.warning("Invalid request or status for approval: " + requestId);
                return false;
            }

            Book book = bookService.findBookById(bookId);
            if (book == null || !"Requested".equals(book.getRequestBorrowStatus())) {
                LOGGER.warning("Invalid book or status for approval: " + bookId);
                return false;
            }

            Student student = storage.findStudentById(studentId);
            if (student == null) {
                LOGGER.warning("Student not found: " + studentId);
                return false;
            }

            // Update book details
            book.setBorrowerId(student.getStudentId());
            book.setBorrowerName(student.getStudentName());
            book.setIssueDate(new Date());
            book.setDueDate(calculateDueDate(new Date()));
            book.setRequestBorrowStatus("Approved");
            book.setAvailability("Unavailable");
            bookService.updateBook(book);

            // Update request details
            request.setStatus("Approved");
            request.setFulfilled(true);
            storage.updateRequest(request);

            // Remove the approved request from the queue
            requestQueue.removeRequest(request);

            LOGGER.info("Request approved successfully: " + requestId);
            return true;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error approving request: " + requestId, e);
            return false;
        }
    }

    public boolean rejectRequest(String requestId) {
        LOGGER.info("Attempting to reject request: " + requestId);
        try {
            Request request = requestQueue.findRequestById(requestId);
            if (request == null || !"Requested".equals(request.getStatus())) {
                LOGGER.warning("Invalid request or status for rejection: " + requestId);
                return false;
            }

            // Update request details
            request.setStatus("Rejected");
            request.setFulfilled(true);
            storage.updateRequest(request);

            // Update book status
            Book book = request.getBook();
            if (book != null) {
                book.setRequestBorrowStatus("Available");
                book.setRequestId(null);
                book.setRequestDate(null);
                book.setAvailability("Available");
                bookService.updateBook(book);
            }

            // Remove the rejected request from the queue
            requestQueue.removeRequest(request);

            LOGGER.info("Request rejected successfully: " + requestId);
            return true;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error rejecting request: " + requestId, e);
            return false;
        }
    }

    public Request findRequestById(String requestId) {
        return requestQueue.findRequestById(requestId);
    }

    private Date calculateDueDate(Date issueDate) {
        // Add 14 days to the issue date
        return new Date(issueDate.getTime() + 14L * 24 * 60 * 60 * 1000);
    }
    
    public boolean saveRequests() {
        try {
            storage.saveData();
            return true;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error saving requests", e);
            return false;
        }
    }
}
