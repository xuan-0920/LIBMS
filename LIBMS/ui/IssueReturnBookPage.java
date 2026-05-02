package LIBMS.ui;

import LIBMS.services.BookService;
import LIBMS.services.RequestService;
import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Book;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.LinkedList;

public class IssueReturnBookPage extends JFrame implements ActionListener {
    private final JLabel titleLabel;
    private final JLabel requestIDLabel, bookIDLabel, studentIDLabel, dateLabel;
    private final JTextField requestIDTextField, bookIDTextField, studentIDTextField, dateTextField;
    private final JButton searchButton, returnBookButton, saveButton, cancelButton, approveRequestButton, rejectRequestButton, clearAllButton;
    private final JTable bookTable;

    private final BookService bookService;
    private final RequestService requestService;
    private LinkedList<Book> books;

    public IssueReturnBookPage(BookService bookService, RequestService requestService) {
        this.bookService = bookService;
        this.requestService = requestService;

        this.books = bookService.getAllBooks();

        setTitle("Issue/Return Book Page");
        setSize(1200, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        titleLabel = new JLabel("Issue/Return Book Page");
        titleLabel.setBounds(500, 20, 200, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        // UI Setup
        requestIDLabel = new JLabel("Request ID:");
        requestIDLabel.setBounds(10, 60, 100, 20);
        add(requestIDLabel);

        requestIDTextField = new JTextField();
        requestIDTextField.setBounds(100, 60, 100, 20);
        add(requestIDTextField);

        bookIDLabel = new JLabel("Book ID:");
        bookIDLabel.setBounds(220, 60, 100, 20);
        add(bookIDLabel);

        bookIDTextField = new JTextField();
        bookIDTextField.setBounds(300, 60, 100, 20);
        add(bookIDTextField);

        studentIDLabel = new JLabel("Student ID:");
        studentIDLabel.setBounds(420, 60, 100, 20);
        add(studentIDLabel);

        studentIDTextField = new JTextField();
        studentIDTextField.setBounds(500, 60, 100, 20);
        add(studentIDTextField);

        dateLabel = new JLabel("Date:");
        dateLabel.setBounds(630, 60, 100, 20);
        add(dateLabel);

        dateTextField = new JTextField();
        dateTextField.setBounds(680, 60, 100, 20);
        add(dateTextField);

        searchButton = new JButton("Search");
        searchButton.setBounds(1070, 60, 100, 20);
        searchButton.addActionListener(this);
        add(searchButton);

        clearAllButton = new JButton("Clear All");
        clearAllButton.setBounds(950, 60, 100, 20);
        clearAllButton.addActionListener(this);
        add(clearAllButton);

        // Update table columns
        String[] bookColumns = {"Request ID", "Book ID", "Title", "Student ID", "Student Name", "Request Date", "Issue Date", "Due Date", "Status"};
        DefaultTableModel bookModel = new DefaultTableModel(bookColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make the table non-editable
            }
        };

        // Create the book table with a custom JTable class for tooltips
        bookTable = new JTable(bookModel) {
            @Override
            public String getToolTipText(java.awt.event.MouseEvent e) {
                java.awt.Point p = e.getPoint();
                int rowIndex = rowAtPoint(p);
                int colIndex = columnAtPoint(p);
                try {
                    return getValueAt(rowIndex, colIndex).toString();
                } catch (RuntimeException ex) {
                    return null;
                }
            }
        };

        JScrollPane bookScrollPane = new JScrollPane(bookTable);
        bookScrollPane.setBounds(10, 100, 1160, 400);
        add(bookScrollPane);

        // Buttons Setup
        returnBookButton = new JButton("Return Book");
        returnBookButton.setBounds(10, 520, 120, 20);
        returnBookButton.addActionListener(this);
        add(returnBookButton);

        approveRequestButton = new JButton("Approve Request");
        approveRequestButton.setBounds(140, 520, 150, 20);
        approveRequestButton.addActionListener(this);
        add(approveRequestButton);

        rejectRequestButton = new JButton("Reject Request");
        rejectRequestButton.setBounds(300, 520, 150, 20);
        rejectRequestButton.addActionListener(this);
        add(rejectRequestButton);

        saveButton = new JButton("Save");
        saveButton.setBounds(460, 520, 100, 20);
        saveButton.addActionListener(this);
        add(saveButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(1070, 520, 100, 20);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Center-align table cell contents
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        TableColumnModel columnModel = bookTable.getColumnModel();
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        // Initially display all books
        updateBookTable(bookService.getAllBooks());
    }

    public void updateBookTable(LinkedList<Book> books) {
        this.books = books;
        DefaultTableModel bookModel = (DefaultTableModel) bookTable.getModel();
        bookModel.setRowCount(0);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

        for (Book book : books) {
            bookModel.addRow(new Object[]{
                    book.getRequestId(),
                    book.getBookId(),
                    book.getTitle(),
                    book.getBorrowerId(),
                    book.getBorrowerName(),
                    book.getRequestDate() != null ? dateFormat.format(book.getRequestDate()) : "",
                    book.getIssueDate() != null ? dateFormat.format(book.getIssueDate()) : "",
                    book.getDueDate() != null ? dateFormat.format(book.getDueDate()) : "",
                    book.getRequestBorrowStatus()
            });
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            performSearch();
        } else if (e.getSource() == clearAllButton) {
            clearAllInputs();
        } else if (e.getSource() == returnBookButton) {
            performReturnBook();
        } else if (e.getSource() == saveButton) {
            performSave();
        } else if (e.getSource() == cancelButton) {
            this.dispose();
        } else if (e.getSource() == approveRequestButton) {
            performApproveRequest();
        } else if (e.getSource() == rejectRequestButton) {
            performRejectRequest();
        }
    }

    private void performSearch() {
        String requestId = requestIDTextField.getText().toLowerCase();
        String bookId = bookIDTextField.getText().toLowerCase();
        String studentId = studentIDTextField.getText().toLowerCase();
        String date = dateTextField.getText().toLowerCase();
    
        LinkedList<Book> filteredBooks = new LinkedList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    
        for (Book book : books) {
            boolean matches = true;
    
            // Check if any field contains the search text
            if (!requestId.isEmpty() && !book.getRequestId().toLowerCase().contains(requestId)) {
                matches = false;
            }
    
            if (matches && !bookId.isEmpty() && !book.getBookId().toLowerCase().contains(bookId)) {
                matches = false;
            }
    
            if (matches && !studentId.isEmpty() && !book.getBorrowerId().toLowerCase().contains(studentId)) {
                matches = false;
            }
    
            if (matches && !date.isEmpty()) {
                String formattedRequestDate = book.getRequestDate() != null ? dateFormat.format(book.getRequestDate()).toLowerCase() : "";
                String formattedIssueDate = book.getIssueDate() != null ? dateFormat.format(book.getIssueDate()).toLowerCase() : "";
                String formattedDueDate = book.getDueDate() != null ? dateFormat.format(book.getDueDate()).toLowerCase() : "";
                
                if (!formattedRequestDate.contains(date) && !formattedIssueDate.contains(date) && !formattedDueDate.contains(date)) {
                    matches = false;
                }
            }
    
            if (matches) {
                filteredBooks.add(book);
            }
        }
    
        updateBookTable(filteredBooks);
    }    

    private void clearAllInputs() {
        requestIDTextField.setText("");
        bookIDTextField.setText("");
        studentIDTextField.setText("");
        dateTextField.setText("");
        updateBookTable(bookService.getAllBooks());
    }

    private void performReturnBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow != -1) {
            String bookId = (String) bookTable.getValueAt(selectedRow, 1);
            String status = (String) bookTable.getValueAt(selectedRow, 8);
            if ("Approved".equalsIgnoreCase(status)) {
                if (bookService.returnBook(bookId)) {
                    JOptionPane.showMessageDialog(this, "Book returned successfully.");
                    updateBookTable(bookService.getAllBooks());
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to return book.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Only approved books can be returned.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a book to return.");
        }
    }

    private void performApproveRequest() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow != -1) {
            String requestId = (String) bookTable.getValueAt(selectedRow, 0);
            String bookId = (String) bookTable.getValueAt(selectedRow, 1);
            String studentId = (String) bookTable.getValueAt(selectedRow, 3);
            if (requestService.approveRequest(requestId, bookId, studentId)) {
                JOptionPane.showMessageDialog(this, "Request approved successfully.");
                updateBookTable(bookService.getAllBooks());
            } else {
                JOptionPane.showMessageDialog(this, "Failed to approve request.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a request to approve.");
        }
    }

    private void performRejectRequest() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow != -1) {
            String requestId = (String) bookTable.getValueAt(selectedRow, 0);
            if (requestService.rejectRequest(requestId)) {
                JOptionPane.showMessageDialog(this, "Request rejected successfully.");
                updateBookTable(bookService.getAllBooks());
            } else {
                JOptionPane.showMessageDialog(this, "Failed to reject request.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a request to reject.");
        }
    }

    private void performSave() {
        LinkedList<Book> updatedBooks = new LinkedList<>();
        DefaultTableModel bookModel = (DefaultTableModel) bookTable.getModel();
        
        // Collect updated books from the table model
        for (int i = 0; i < bookModel.getRowCount(); i++) {
            String bookId = (String) bookModel.getValueAt(i, 1);
            Book book = bookService.findBookById(bookId);
            
            if (book != null) {
                book.setTitle((String) bookModel.getValueAt(i, 2));
                book.setBorrowerId((String) bookModel.getValueAt(i, 3));
                book.setBorrowerName((String) bookModel.getValueAt(i, 4));
                // Update dates and status as needed
                updatedBooks.add(book);
            }
        }
        
        bookService.updateBookData(updatedBooks);
        requestService.saveRequests(); // Save requests as well
    
        JOptionPane.showMessageDialog(this, "Data saved successfully.");
    }

    public static void main(String[] args) {
        // Initialize storage and request queue
        LinkedListStorage storage = new LinkedListStorage();
        RequestQueue requestQueue = new RequestQueue();
    
        // Initialize services with storage and requestQueue
        BookService bookService = new BookService(storage);
        RequestService requestService = new RequestService(requestQueue, storage);
    
        // Launch the Issue/Return Book Page
        SwingUtilities.invokeLater(() -> {
            IssueReturnBookPage issueReturnBookPage = new IssueReturnBookPage(bookService, requestService);
            issueReturnBookPage.setVisible(true);
        });
    }
}
