package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.dataStructures.RequestQueue;
import LIBMS.models.Book;
import LIBMS.services.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.LinkedList;

public class RequestedBorrowedBookList extends JFrame implements ActionListener {

    private final JTextField bookIDTextField, isbnTextField, bookTitleTextField, authorsTextField, publisherTextField, publicationDateTextField;
    private final JComboBox<String> categoriesComboBox;
    private final JButton searchButton, clearAllButton, cancelButton;
    private final JTable bookTable;

    private final BookService bookService;
    private LinkedList<Book> books;
    private final String studentID;
    private final LinkedListStorage storage;
    private final RequestQueue requestQueue;

    public RequestedBorrowedBookList(LinkedListStorage storage, RequestQueue requestQueue, String studentID) {
        this.studentID = studentID;
        this.bookService = new BookService(storage);
        this.books = bookService.getAllBooks();
        this.storage = storage;
        this.requestQueue = requestQueue;

        setTitle("Requested/Borrowed Book List");
        setSize(945, 610);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Page Title
        JLabel titleLabel = new JLabel("Requested/Borrowed Book List", JLabel.CENTER);
        titleLabel.setBounds(320, 5, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        bookIDTextField = createTextField(120, 40, 100, 20);
        isbnTextField = createTextField(340, 40, 100, 20);
        bookTitleTextField = createTextField(560, 40, 100, 20);
        authorsTextField = createTextField(120, 70, 100, 20);
        publisherTextField = createTextField(340, 70, 100, 20);
        publicationDateTextField = createTextField(560, 70, 100, 20);

        String[] categories = {"All", "Arts & Music", "Business", "Economics", "Fantasy", "Library & Information Science"};
        categoriesComboBox = createComboBox(categories, 770, 40, 150, 20);

        clearAllButton = createButton("Clear All", 10, 100, 100, 20);
        searchButton = createButton("Search", 820, 100, 100, 20);
        cancelButton = createButton("Cancel", 820, 540, 100, 20);

        add(createLabel("Book ID:", 10, 40, 100, 20));
        add(bookIDTextField);

        add(createLabel("ISBN:", 230, 40, 100, 20));
        add(isbnTextField);

        add(createLabel("Title:", 450, 40, 100, 20));
        add(bookTitleTextField);

        add(createLabel("Author(s):", 10, 70, 100, 20));
        add(authorsTextField);

        add(createLabel("Publisher:", 230, 70, 100, 20));
        add(publisherTextField);

        add(createLabel("Publication Date:", 450, 70, 100, 20));
        add(publicationDateTextField);

        add(createLabel("Category(s):", 670, 40, 100, 20));
        add(categoriesComboBox);

        add(clearAllButton);
        add(searchButton);
        add(cancelButton);

        bookTable = createBookTable();
        JScrollPane bookScrollPane = new JScrollPane(bookTable);
        bookScrollPane.setBounds(10, 130, 910, 400);
        add(bookScrollPane);

        setVisible(true);
        updateTables();
    }

    private JTextField createTextField(int x, int y, int width, int height) {
        JTextField textField = new JTextField();
        textField.setBounds(x, y, width, height);
        return textField;
    }

    private JComboBox<String> createComboBox(String[] items, int x, int y, int width, int height) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setBounds(x, y, width, height);
        return comboBox;
    }

    private JButton createButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.addActionListener(this);
        return button;
    }

    private JLabel createLabel(String text, int x, int y, int width, int height) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, width, height);
        return label;
    }

    private JTable createBookTable() {
        String[] bookColumns = {"Request ID", "Book ID", "ISBN", "Book Title", "Authors", "Publisher", "Publication Date", "Category", "Student ID", "Student Name", "Issue Date", "Due Date", "Request/Borrow Status"};
        DefaultTableModel bookModel = new DefaultTableModel(bookColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make the table non-editable
            }
        };
        JTable bookTable = new JTable(bookModel) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (c instanceof JComponent) {
                    JComponent jc = (JComponent) c;
                    jc.setToolTipText(getValueAt(row, column).toString());
                }
                return c;
            }
        };

        // Center-align table cell contents
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        TableColumnModel bookColumnModel = bookTable.getColumnModel();
        for (int i = 0; i < bookColumnModel.getColumnCount(); i++) {
            bookColumnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        return bookTable;
    }

    private void updateTables() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Clear the table before updating
        DefaultTableModel bookModel = (DefaultTableModel) bookTable.getModel();
        bookModel.setRowCount(0);

        // Update Book Table
        for (Book book : books) {
            if (studentID.equals(book.getBorrowerId())) {
                Object[] rowData = new Object[]{
                    book.getRequestId(), // New Request ID column
                    book.getBookId(),
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthors(),
                    book.getPublisher(),
                    book.getPublicationDate(),
                    book.getCategories(),
                    book.getBorrowerId(),
                    book.getBorrowerName(),
                    book.getIssueDate() != null ? sdf.format(book.getIssueDate()) : "",
                    book.getDueDate() != null ? sdf.format(book.getDueDate()) : "",
                    book.getRequestBorrowStatus().equals("Available") ? "Rejected" : book.getRequestBorrowStatus()
                };
                bookModel.addRow(rowData);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            handleSearch();
        } else if (e.getSource() == clearAllButton) {
            clearAllInputs();
        } else if (e.getSource() == cancelButton) {
            // Navigate back to StudentPage
            new StudentPage(storage, requestQueue, studentID).setVisible(true);
            dispose(); // Close the current window
        }
    }

    private void handleSearch() {
        String bookID = bookIDTextField.getText().trim().toLowerCase();
        String isbn = isbnTextField.getText().trim().toLowerCase();
        String bookTitle = bookTitleTextField.getText().trim().toLowerCase();
        String authors = authorsTextField.getText().trim().toLowerCase();
        String publisher = publisherTextField.getText().trim().toLowerCase();
        String publicationDate = publicationDateTextField.getText().trim().toLowerCase();
        String category = ((String) categoriesComboBox.getSelectedItem()).toLowerCase();

        // Clear the table
        DefaultTableModel bookModel = (DefaultTableModel) bookTable.getModel();
        bookModel.setRowCount(0);

        // Update Book Table based on search criteria
        for (Book book : books) {
            boolean matches = true;
            if (!bookID.isEmpty() && !book.getBookId().toLowerCase().contains(bookID)) matches = false;
            if (!isbn.isEmpty() && !book.getIsbn().toLowerCase().contains(isbn)) matches = false;
            if (!bookTitle.isEmpty() && !book.getTitle().toLowerCase().contains(bookTitle)) matches = false;
            if (!authors.isEmpty() && !book.getAuthors().toLowerCase().contains(authors)) matches = false;
            if (!publisher.isEmpty() && !book.getPublisher().toLowerCase().contains(publisher)) matches = false;
            if (!publicationDate.isEmpty() && !book.getPublicationDate().toLowerCase().contains(publicationDate)) matches = false;
            if (!category.equals("all") && !book.getCategories().toLowerCase().contains(category)) matches = false;

            if (matches && studentID.equals(book.getBorrowerId())) {
                Object[] rowData = new Object[]{
                    book.getRequestId(), // New Request ID column
                    book.getBookId(),
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthors(),
                    book.getPublisher(),
                    book.getPublicationDate(),
                    book.getCategories(),
                    book.getBorrowerId(),
                    book.getBorrowerName(),
                    book.getIssueDate() != null ? new SimpleDateFormat("dd/MM/yyyy").format(book.getIssueDate()) : "",
                    book.getDueDate() != null ? new SimpleDateFormat("dd/MM/yyyy").format(book.getDueDate()) : "",
                    book.getRequestBorrowStatus().equals("Available") ? "Rejected" : book.getRequestBorrowStatus()
                };
                bookModel.addRow(rowData);
            }
        }
    }

    private void clearAllInputs() {
        bookIDTextField.setText("");
        isbnTextField.setText("");
        bookTitleTextField.setText("");
        authorsTextField.setText("");
        publisherTextField.setText("");
        publicationDateTextField.setText("");
        categoriesComboBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        // Sample data and initialization
        LinkedListStorage storage = new LinkedListStorage(); // Initialize LinkedListStorage
        RequestQueue requestQueue = new RequestQueue(); // Initialize RequestQueue
        String sampleStudentID = "72953"; // Sample student ID

        // Create an instance of RequestedBorrowedBookList
        SwingUtilities.invokeLater(() -> {
            new RequestedBorrowedBookList(storage, requestQueue, sampleStudentID);
        });
    }
}
