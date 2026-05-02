package LIBMS.dataStructures;

import LIBMS.models.*;

import java.io.*;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.Map;

public class LinkedListStorage {
    // LinkedLists to store different entities
    private LinkedList<Book> books;
    private LinkedList<Admin> admins;
    private LinkedList<Librarian> librarians;
    private LinkedList<Student> students;
    private RequestQueue requestQueue;

    private static final String DATA_FILE = "libraryData.txt";

    public LinkedListStorage() {
        this.books = new LinkedList<>();
        this.admins = new LinkedList<>();
        this.librarians = new LinkedList<>();
        this.students = new LinkedList<>();
        this.requestQueue = new RequestQueue();

        loadData(); // Load existing data from file
        if (students.isEmpty() && librarians.isEmpty() && admins.isEmpty() && books.isEmpty()) {
            initializeData(); // Initialize sample data if file is empty
        }
    }

    
    // Initialization Methods

    /**
     * Initializes sample data for admins, librarians, students, and books.
     */
    private void initializeData() {
        initializeAdmins();
        initializeLibrarians();
        initializeStudents();
        initializeBooks();
    }

    private void initializeAdmins() {
        try {
            Admin admin1 = new Admin("10021", "Sevina Lew", "10021@ucsiuniversity.edu.my", "abc123", "29/03/2024");
            admins.add(admin1);
            Admin admin2 = new Admin("10022", "Jonathan Kon", "10022@ucsiuniversity.edu.my", "def456", "06/05/2024");
            admins.add(admin2);
        } catch (IllegalArgumentException e) {
            System.err.println("Error initializing admins: " + e.getMessage());
        }
    }

    private void initializeLibrarians() {
        try {
            Librarian librarian1 = new Librarian("62546", "Yuan Wen Lew", "62546@ucsiuniversity.edu.my", "123abc", "29/03/2024");
            librarians.add(librarian1);
            Librarian librarian2 = new Librarian("66459", "Mun Fai Kon", "66459@ucsiuniversity.edu.my", "456def", "06/05/2024");
            librarians.add(librarian2);
        } catch (IllegalArgumentException e) {
            System.err.println("Error initializing librarians: " + e.getMessage());
        }
    }

    private void initializeStudents() {
        try {
            Student student1 = new Student("72953", "Allen Tian", "72953@ucsiuniversity.edu.my", "123", "01/06/2024");
            students.add(student1);
            Student student2 = new Student("70097", "Yu Xuan Tee", "70097@ucsiuniversity.edu.my", "456", "11/10/2024");
            students.add(student2);
            Student student3 = new Student("57989", "Ju Guan Saw", "57989@ucsiuniversity.edu.my", "789", "23/05/2024");
            students.add(student3);
        } catch (IllegalArgumentException e) {
            System.err.println("Error initializing students: " + e.getMessage());
        }
    }

    private void initializeBooks() {
        try {
            Book book1 = new Book("LI001", "9781610694735", "Internet Technologies and Information Services (Library and Information Science Text Series) 2nd Edition",
                    "Joseph B. Miller", "Libraries Unlimited", "26/08/2014", "Library & Information Science");
            books.add(book1);
            Book book2 = new Book("EC001", "9780465060733", "Basic Economics (5th Edition)",
                    "Thomas Sowell", "Basic Books", "02/12/2014", "Economics");
            books.add(book2);
        } catch (IllegalArgumentException e) {
            System.err.println("Error initializing books: " + e.getMessage());
        }
    }

    // Data Access Methods

    // Books

    /**
     * Returns all books.
     * @return LinkedList of books
     */
    public LinkedList<Book> getAllBooks() {
        return books;
    }

    /**
     * Finds a book by its ID.
     * @param bookId the ID of the book to find
     * @return the book if found, otherwise null
     */
    public Book findBookById(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                return book;
            }
        }
        return null;
    }

    /**
     * Adds a new book.
     * @param book the book to add
     */
    public void addBook(Book book) {
        books.add(book);
        saveData(); // Save changes to file
    }

    /**
     * Updates an existing book.
     * @param book the book with updated details
     */
    public void updateBook(Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equals(book.getBookId())) {
                books.set(i, book);
                saveData(); // Save changes to file
                return;
            }
        }
    }

    /**
     * Removes a book by its ID.
     * @param bookId the ID of the book to remove
     */
    public void removeBook(String bookId) {
        books.removeIf(book -> book.getBookId().equals(bookId));
        saveData(); // Save changes to file
    }

    /**
     * Updates the list of books with a new list.
     * @param updatedBooks the new list of books
     */
    public void updateBooks(LinkedList<Book> updatedBooks) {
        this.books = updatedBooks;
        saveData(); // Save changes to file
    }

    // Admins

    /**
     * Returns all admins.
     * @return LinkedList of admins
     */
    public LinkedList<Admin> getAdmins() {
        return admins;
    }

    /**
     * Finds an admin by their ID.
     * @param adminId the ID of the admin to find
     * @return the admin if found, otherwise null
     */
    public Admin findAdminById(String adminId) {
        for (Admin admin : admins) {
            if (admin.getAdminId().equals(adminId)) {
                return admin;
            }
        }
        return null;
    }

    // Librarians

    /**
     * Returns all librarians.
     * @return LinkedList of librarians
     */
    public LinkedList<Librarian> getLibrarians() {
        return librarians;
    }

    /**
     * Finds a librarian by their ID.
     * @param librarianId the ID of the librarian to find
     * @return the librarian if found, otherwise null
     */
    public Librarian findLibrarianById(String librarianId) {
        for (Librarian librarian : librarians) {
            if (librarian.getLibrarianId().equals(librarianId)) {
                return librarian;
            }
        }
        return null;
    }

    /**
     * Adds a new librarian.
     * @param librarian the librarian to add
     */
    public void addLibrarian(Librarian librarian) {
        librarians.add(librarian);
        saveData(); // Save changes to file
    }

    /**
     * Deletes a librarian by their ID.
     * @param librarianId the ID of the librarian to delete
     */
    public void deleteLibrarian(String librarianId) {
        librarians.removeIf(librarian -> librarian.getLibrarianId().equals(librarianId));
        saveData(); // Save changes to file
    }

    /**
     * Updates the list of librarians with a new list.
     * @param updatedLibrarians the new list of librarians
     */
    public void updateLibrarians(LinkedList<Librarian> updatedLibrarians) {
        // Create a map of librarian IDs to librarians from the updated list
        Map<String, Librarian> updatedLibrarianMap = new HashMap<>();
        for (Librarian librarian : updatedLibrarians) {
            updatedLibrarianMap.put(librarian.getLibrarianId(), librarian);
        }

        // Iterate through the existing librarians and update their details
        for (int i = 0; i < librarians.size(); i++) {
            Librarian currentLibrarian = librarians.get(i);
            if (updatedLibrarianMap.containsKey(currentLibrarian.getLibrarianId())) {
                librarians.set(i, updatedLibrarianMap.get(currentLibrarian.getLibrarianId()));
            }
        }

        // Add new librarians that are not already in the list
        for (Librarian updatedLibrarian : updatedLibrarians) {
            if (!updatedLibrarianMap.containsKey(updatedLibrarian.getLibrarianId())) {
                librarians.add(updatedLibrarian);
            }
        }
        saveData(); // Save changes to file
    }

    // Students

    /**
     * Returns all students.
     * @return LinkedList of students
     */
    public LinkedList<Student> getStudents() {
        return students;
    }

    /**
     * Finds a student by their ID.
     * @param studentId the ID of the student to find
     * @return the student if found, otherwise null
     */
    public Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    /**
     * Updates the list of students with a new list.
     * @param updatedStudents the new list of students
     */
    public void updateStudents(LinkedList<Student> updatedStudents) {
        // Create a map of student IDs to students from the updated list
        Map<String, Student> updatedStudentMap = new HashMap<>();
        for (Student student : updatedStudents) {
            updatedStudentMap.put(student.getStudentId(), student);
        }

        // Iterate through the existing students and update their details
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (updatedStudentMap.containsKey(currentStudent.getStudentId())) {
                students.set(i, updatedStudentMap.get(currentStudent.getStudentId()));
            }
        }

        // Add new students that are not already in the list
        for (Student updatedStudent : updatedStudents) {
            if (!updatedStudentMap.containsKey(updatedStudent.getStudentId())) {
                students.add(updatedStudent);
            }
        }
        saveData(); // Save changes to file
    }

    // Requests

    /**
     * Returns all requests in the queue.
     * @return LinkedList of requests
     */
    public LinkedList<Request> getAllRequests() {
        return requestQueue.getAllRequests();
    }

    /**
     * Finds a request by its ID.
     * @param requestId the ID of the request to find
     * @return the request if found, otherwise null
     */
    public Request findRequestById(String requestId) {
        return requestQueue.findRequestById(requestId);
    }

    /**
     * Adds a new request to the queue.
     * @param request the request to add
     */
    public void addRequest(Request request) {
        requestQueue.enqueue(request);
        saveData(); // Save changes to file
    }

    /**
     * Updates an existing request.
     * @param updatedRequest the request with updated details
     */
    public void updateRequest(Request updatedRequest) {
        requestQueue.updateRequest(updatedRequest);
        saveData(); // Save changes to file
    }

    /**
     * Removes and returns the first request in the queue.
     * @return the request removed from the queue
     */
    public Request dequeueRequest() {
        Request request = requestQueue.dequeue();
        saveData(); // Save changes to file
        return request;
    }

    /**
     * Clears all requests from the queue.
     */
    public void clearRequests() {
        requestQueue.clear(); // Clear the request queue
        saveData(); // Save changes to file
    }

    // Data Persistence Methods

    /**
     * Saves all data to a file using ObjectOutputStream.
     */
    public void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(books);
            out.writeObject(admins);
            out.writeObject(librarians);
            out.writeObject(students);
            out.writeObject(requestQueue);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads data from a file using ObjectInputStream.
     * Initializes data if file is not found or data is corrupted.
     */
    @SuppressWarnings("unchecked")
    private void loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            books = (LinkedList<Book>) in.readObject();
            admins = (LinkedList<Admin>) in.readObject();
            librarians = (LinkedList<Librarian>) in.readObject();
            students = (LinkedList<Student>) in.readObject();
            requestQueue = (RequestQueue) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            initializeData(); // Initialize data if loading fails
        }
    }


    // Getters and Setters for RequestQueue

    // Returns the request queue.
    public RequestQueue getRequestQueue() {
        return requestQueue;
    }

    // Sets the request queue and saves the changes.
    public void setRequestQueue(RequestQueue requestQueue) {
        this.requestQueue = requestQueue;
        saveData(); // Save changes to file
    }

    // Updates the status of a specific request by ID.
    public void updateRequestStatus(String requestId, String updatedStatus) {
        Request request = findRequestById(requestId);
        if (request != null) {
            request.setStatus(updatedStatus);
            saveData(); // Save changes to file
        } else {
            System.err.println("Request not found with ID: " + requestId);
        }
    }
}
