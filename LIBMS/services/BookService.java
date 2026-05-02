package LIBMS.services;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.models.Book;
import LIBMS.models.Request;
import LIBMS.models.Student;

import java.util.Date;
import java.util.LinkedList;

/**
 * Provides services for managing books in the library.
 * Uses LinkedListStorage for storing book data.
 */
public class BookService {
    private final LinkedListStorage storage;

    /**
     * Constructs a BookService with the given storage.
     * @param storage storage used for managing book data
     */
    public BookService(LinkedListStorage storage) {
        this.storage = storage;
    }

    /**
     * Retrieves all books from storage.
     * @return a LinkedList of all books
     */
    public LinkedList<Book> getAllBooks() {
        return storage.getAllBooks();
    }

    /**
     * Finds a book by its ID.
     * @param bookId ID of the book to find
     * @return the Book with the specified ID, or null if not found
     */
    public Book findBookById(String bookId) {
        return storage.findBookById(bookId);
    }

    /**
     * Adds a new book to the storage.
     * @param book the Book to add
     */
    public void addBook(Book book) {
        storage.getAllBooks().add(book);
        storage.saveData(); // Save changes to file
    }

    /**
     * Updates an existing book in the storage. If the book is not found, it will be added.
     * @param book the Book with updated details
     */
    public void updateBook(Book book) {
        LinkedList<Book> books = storage.getAllBooks();
        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equals(book.getBookId())) {
                books.set(i, book);
                found = true;
                break;
            }
        }
        if (!found) {
            books.add(book);
        }
        storage.saveData(); // Save changes to file
    }

    /**
     * Deletes a book by its ID.
     * @param bookId ID of the book to delete
     */
    public void deleteBook(String bookId) {
        LinkedList<Book> books = storage.getAllBooks();
        books.removeIf(book -> book.getBookId().equals(bookId));
        storage.saveData(); // Save changes to file
    }

    /**
     * Checks if a book is available.
     * @param bookId ID of the book to check
     * @return true if the book is available, false otherwise
     */
    public boolean isBookAvailable(String bookId) {
        Book book = findBookById(bookId);
        return book != null && book.isBookAvailable();
    }

    /**
     * Returns a book and updates its status.
     * @param bookId ID of the Book to return
     */
    public boolean returnBook(String bookId) {
        Book book = findBookById(bookId);
        if (book != null) {
            book.returnBook();
            updateBook(book);
            return true;
        }
        return false;
    }

    /**
     * Borrows a book for a student by creating a request and updating the book's status.
     * @param bookID ID of the book to borrow
     * @param studentID ID of the student borrowing the book
     */
    public void borrowBook(String bookID, String studentID) {
        Book book = findBookById(bookID);
        if (book != null && book.isBookAvailable()) {
            Student student = storage.findStudentById(studentID);
            if (student != null) {
                Request request = new Request("REQ_" + System.currentTimeMillis(), student, book, new Date());
                storage.addRequest(request); // Add request to storage
                book.setRequestBorrowStatus("Requested");
                updateBook(book);
            }
        }
    }

    /**
     * Updates book data with a list of updated books.
     * @param updatedBooks list of books with updated details
     */
    public void updateBookData(LinkedList<Book> updatedBooks) {
        LinkedList<Book> existingBooks = storage.getAllBooks();
        for (Book updatedBook : updatedBooks) {
            boolean found = false;
            for (int i = 0; i < existingBooks.size(); i++) {
                if (existingBooks.get(i).getBookId().equals(updatedBook.getBookId())) {
                    existingBooks.set(i, updatedBook);
                    found = true;
                    break;
                }
            }
            if (!found) {
                existingBooks.add(updatedBook);
            }
        }
        storage.updateBooks(existingBooks); // Ensure the updated list is saved
    }

    /**
     * Searches for books based on ID, title, and author.
     * @param bookID ID of the book to search for
     * @param title title of the book to search for
     * @param author author of the book to search for
     * @return a LinkedList of books that match the search criteria
     */
    public LinkedList<Book> searchBooks(String bookID, String title, String author) {
        LinkedList<Book> results = new LinkedList<>();
        for (Book book : storage.getAllBooks()) {
            if ((bookID.isEmpty() || book.getBookId().toLowerCase().contains(bookID.toLowerCase())) &&
                (title.isEmpty() || book.getTitle().toLowerCase().contains(title.toLowerCase())) &&
                (author.isEmpty() || book.getAuthors().toLowerCase().contains(author.toLowerCase()))) {
                results.add(book);
            }
        }
        return results;
    }

    /**
     * Saves the current status of a book.
     * @param book the Book with updated status
     */
    public void saveBookStatus(Book book) {
        updateBook(book);
        storage.saveData(); // Ensure the changes are saved to the storage file
    }

    /**
     * Saves a specific book's information to the storage.
     * If the book exists, it will update the book in storage. If not, it will add the book to storage.
     * @param book the Book to save
     */
    public void saveBook(Book book) {
        LinkedList<Book> books = storage.getAllBooks();
        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equals(book.getBookId())) {
                books.set(i, book);
                found = true;
                break;
            }
        }
        if (!found) {
            books.add(book);
        }
        storage.saveData(); // Ensure the changes are saved to the storage file
    }

    public boolean saveAllBooks() {
        try {
            storage.saveData(); // Save changes to file
            return true;
        } catch (Exception e) {
            // Handle exception if saving fails
            e.printStackTrace();
            return false;
        }
    }
}
