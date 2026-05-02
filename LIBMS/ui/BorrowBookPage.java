package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Book;
import LIBMS.models.Student;
import LIBMS.models.Request;
import LIBMS.services.BookService;
import LIBMS.services.UserService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.util.Date;
import java.util.LinkedList;

public class BorrowBookPage extends JFrame implements ActionListener {

    private final JLabel titleLabel;
    private final JLabel bookTitleLabel, authorLabel;
    private final JTextField bookTitleTextField, authorTextField;
    private final JButton searchButton, borrowBookButton, saveButton, cancelButton;
    private final JTable bookTable;

    private final BookService bookService;
    private final UserService userService;
    private final RequestQueue requestQueue;
    private final LinkedListStorage storage;

    private final String currentStudentId; // Current student ID

    public BorrowBookPage(BookService bookService, UserService userService, RequestQueue requestQueue, LinkedListStorage storage, String studentId) {
        this.bookService = bookService;
        this.userService = userService;
        this.requestQueue = requestQueue;
        this.storage = storage;
        this.currentStudentId = studentId != null ? studentId : "72953"; // Use provided student ID or testing ID

        setTitle("Borrow Book Page");
        setSize(950, 635);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        titleLabel = new JLabel("Borrow Book");
        titleLabel.setBounds(420, 15, 200, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        bookTitleLabel = new JLabel("Title:");
        bookTitleLabel.setBounds(10, 50, 100, 25);
        add(bookTitleLabel);
        bookTitleTextField = new JTextField();
        bookTitleTextField.setBounds(70, 50, 150, 25);
        add(bookTitleTextField);

        authorLabel = new JLabel("Author:");
        authorLabel.setBounds(300, 50, 100, 25);
        add(authorLabel);
        authorTextField = new JTextField();
        authorTextField.setBounds(370, 50, 150, 25);
        add(authorTextField);

        searchButton = new JButton("Search");
        searchButton.setBounds(665, 50, 120, 25);
        searchButton.addActionListener(this);
        add(searchButton);

        borrowBookButton = new JButton("Borrow Book");
        borrowBookButton.setBounds(799, 50, 120, 25);
        borrowBookButton.addActionListener(this);
        add(borrowBookButton);

        saveButton = new JButton("Save");
        saveButton.setBounds(665, 555, 120, 25);
        saveButton.addActionListener(this);
        add(saveButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(799, 555, 120, 25);
        cancelButton.addActionListener(this);
        add(cancelButton);

        String[] columns = {"Book ID", "ISBN", "Book Title", "Authors", "Publisher", "Publication Date", "Category", "Availability"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Makes all cells non-editable
            }
        };
        bookTable = new JTable(model);
        bookTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBounds(10, 90, 910, 450);
        add(scrollPane);

        // Center align table content
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        TableColumnModel columnModel = bookTable.getColumnModel();
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        // Tooltips for table cells
        bookTable.setToolTipText("");
        bookTable.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = bookTable.rowAtPoint(e.getPoint());
                int col = bookTable.columnAtPoint(e.getPoint());
                if (row >= 0 && col >= 0) {
                    Object value = bookTable.getValueAt(row, col);
                    String toolTipText = (value != null) ? value.toString() : "";
                    bookTable.setToolTipText(toolTipText.isEmpty() ? null : toolTipText);
                } else {
                    bookTable.setToolTipText(null);
                }
            }
        });

        updateTable(bookService.getAllBooks());
        setVisible(true);
    }

    private void updateTable(LinkedList<Book> books) {
        DefaultTableModel model = (DefaultTableModel) bookTable.getModel();
        model.setRowCount(0);
        for (Book book : books) {
            model.addRow(new Object[]{
                    book.getBookId(),
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthors(),
                    book.getPublisher(),
                    book.getPublicationDate(),
                    book.getCategories(),
                    book.getAvailability()
            });
        }
    }

    private void searchBooks() {
        String title = bookTitleTextField.getText().trim();
        String author = authorTextField.getText().trim();

        LinkedList<Book> searchResults = bookService.searchBooks("", title, author);
        updateTable(searchResults);
    }

    private void saveBookStatus() {
        LinkedList<Book> books = bookService.getAllBooks();
        // Logic to update status in LinkedListStorage
        bookService.updateBookData(books);
        JOptionPane.showMessageDialog(this, "Book status updated successfully!");
    }

    private String generateUniqueRequestId() {
        LinkedList<Request> allRequests = storage.getAllRequests();
        int maxRequestId = 00000; // Starting value if no requests exist

        for (Request request : allRequests) {
            int currentId = Integer.parseInt(request.getRequestId());
            if (currentId > maxRequestId) {
                maxRequestId = currentId;
            }
        }

        return String.format("%05d", maxRequestId + 1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            searchBooks();
        } else if (e.getSource() == borrowBookButton) {
            int selectedRow = bookTable.getSelectedRow();
            if (selectedRow != -1) {
                String bookID = (String) bookTable.getValueAt(selectedRow, 0);

                // Validate and process book borrowing
                Book requestedBook = bookService.findBookById(bookID);

                if (requestedBook != null) {
                    if (bookService.isBookAvailable(bookID)) {
                        Student requestingStudent = userService.findStudentById(currentStudentId);

                        if (requestingStudent != null) {
                            String requestId = generateUniqueRequestId();
                            Date requestDate = new Date(); // Set the request date
                            Request request = new Request(requestId, requestingStudent, requestedBook, requestDate);

                            // Enqueue the request
                            requestQueue.enqueue(request);

                            // Update the book's status
                            requestedBook.setAvailability("Unavailable");
                            requestedBook.setRequestBorrowStatus("Requested");
                            requestedBook.setBorrowerId(requestingStudent.getStudentId()); // Set borrower ID
                            requestedBook.setBorrowerName(requestingStudent.getStudentName()); // Set borrower Name
                            requestedBook.setRequestId(requestId);
                            requestedBook.setRequestDate(requestDate); // Set the request date
                            bookService.updateBook(requestedBook);

                            // Add the request to storage
                            storage.addRequest(request);

                            JOptionPane.showMessageDialog(this, "Book borrowing request added to the queue with ID: " + requestId);

                            // Optionally display the contents of the queue for debugging
                            System.out.println("Current Queue: " + requestQueue.getAllRequests());

                            updateTable(bookService.getAllBooks());
                        } else {
                            JOptionPane.showMessageDialog(this, "Student with ID " + currentStudentId + " not found.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Book is not available for borrowing.");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Book ID.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a book to borrow.");
            }
        } else if (e.getSource() == saveButton) {
            saveBookStatus();

        } else if (e.getSource() == cancelButton) {
            dispose();
        }
    }

    public static void main(String[] args) {
        // Initialize services and storage (assuming LinkedListStorage is properly implemented)
        LinkedListStorage storage = new LinkedListStorage();
        UserService userService = new UserService(storage);
        BookService bookService = new BookService(storage);
        RequestQueue requestQueue = new RequestQueue();

        // Create and show BorrowBookPage with testing student ID
        new BorrowBookPage(bookService, userService, requestQueue, storage, null);
    }
}
