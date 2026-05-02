package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.models.Book;
import LIBMS.services.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;

public class BookList extends JFrame implements ActionListener {

    private final JLabel titleLabel;
    private final JLabel bookIDLabel, isbnLabel, bookTitleLabel, authorsLabel, publisherLabel, publicationDateLabel, categoriesLabel;
    private final JTextField bookIDTextField, isbnTextField, bookTitleTextField, authorsTextField, publisherTextField, publicationDateTextField;
    private final JComboBox<String> categoriesComboBox;
    private final JButton searchButton, addBookButton, deleteBookButton, cancelButton, saveButton, clearAllButton;
    private final JTable bookTable;

    private final BookService bookService;
    private final LinkedListStorage storage;
    private LinkedList<Book> books;

    public BookList(LinkedListStorage storage) {
        this.storage = storage;
        this.bookService = new BookService(storage);
        this.books = bookService.getAllBooks();

        setTitle("Book List Page");
        setSize(950, 630);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        titleLabel = new JLabel("Book List");
        titleLabel.setBounds(10, 10, 100, 20);
        add(titleLabel);

        bookIDLabel = new JLabel("Book ID:");
        bookIDLabel.setBounds(10, 40, 100, 20);
        add(bookIDLabel);
        bookIDTextField = new JTextField();
        bookIDTextField.setBounds(120, 40, 100, 20);
        add(bookIDTextField);

        isbnLabel = new JLabel("ISBN:");
        isbnLabel.setBounds(230, 40, 100, 20);
        add(isbnLabel);
        isbnTextField = new JTextField();
        isbnTextField.setBounds(340, 40, 100, 20);
        add(isbnTextField);

        bookTitleLabel = new JLabel("Title:");
        bookTitleLabel.setBounds(450, 40, 100, 20);
        add(bookTitleLabel);
        bookTitleTextField = new JTextField();
        bookTitleTextField.setBounds(560, 40, 100, 20);
        add(bookTitleTextField);

        authorsLabel = new JLabel("Author(s):");
        authorsLabel.setBounds(10, 70, 100, 20);
        add(authorsLabel);
        authorsTextField = new JTextField();
        authorsTextField.setBounds(120, 70, 100, 20);
        add(authorsTextField);

        publisherLabel = new JLabel("Publisher:");
        publisherLabel.setBounds(230, 70, 100, 20);
        add(publisherLabel);
        publisherTextField = new JTextField();
        publisherTextField.setBounds(340, 70, 100, 20);
        add(publisherTextField);

        publicationDateLabel = new JLabel("Publication Date:");
        publicationDateLabel.setBounds(450, 70, 100, 20);
        add(publicationDateLabel);
        publicationDateTextField = new JTextField();
        publicationDateTextField.setBounds(560, 70, 100, 20);
        add(publicationDateTextField);

        categoriesLabel = new JLabel("Category(s):");
        categoriesLabel.setBounds(670, 40, 100, 20);
        add(categoriesLabel);
        String[] categories = {"All", "Arts & Music", "Business", "Economics", "Fantasy", "Library & Information Science"};
        categoriesComboBox = new JComboBox<>(categories);
        categoriesComboBox.setBounds(770, 40, 150, 20);
        add(categoriesComboBox);

        searchButton = new JButton("Search");
        searchButton.setBounds(10, 100, 100, 20);
        searchButton.addActionListener(this);
        add(searchButton);

        addBookButton = new JButton("Add Book");
        addBookButton.setBounds(120, 100, 100, 20);
        addBookButton.addActionListener(this);
        add(addBookButton);

        deleteBookButton = new JButton("Delete Book");
        deleteBookButton.setBounds(230, 100, 100, 20);
        deleteBookButton.addActionListener(this);
        add(deleteBookButton);

        saveButton = new JButton("Save");
        saveButton.setBounds(820, 100, 100, 20);
        saveButton.addActionListener(this);
        add(saveButton);

        //  Clear All button
        clearAllButton = new JButton("Clear All");
        clearAllButton.setBounds(340, 100, 100, 20);
        clearAllButton.addActionListener(this);
        add(clearAllButton);

        String[] columns = {"Book ID", "ISBN", "Book Title", "Author(s)", "Publisher", "Publication Date", "Category(s)"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        bookTable = new JTable(model);
        bookTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBounds(10, 130, 910, 420);
        add(scrollPane);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        TableColumnModel columnModel = bookTable.getColumnModel();
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        bookTable.setToolTipText(""); // Ensure tooltips work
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

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(820, 560, 100, 20);
        cancelButton.addActionListener(this);
        add(cancelButton);

        updateTable();
        setVisible(true);
    }

    private void updateTable() {
        DefaultTableModel model = (DefaultTableModel) bookTable.getModel();
        model.setRowCount(0); // Clear existing rows
        for (Book book : books) {
            model.addRow(new Object[]{
                    book.getBookId(),
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthors(),
                    book.getPublisher(),
                    book.getPublicationDate(),
                    book.getCategories()
            });
        }
    }

    private boolean validateFields() {
        if (bookIDTextField.getText().trim().isEmpty() ||
                isbnTextField.getText().trim().isEmpty() ||
                bookTitleTextField.getText().trim().isEmpty() ||
                authorsTextField.getText().trim().isEmpty() ||
                publisherTextField.getText().trim().isEmpty() ||
                publicationDateTextField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            new SimpleDateFormat("dd/MM/yyyy").parse(publicationDateTextField.getText().trim());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Publication Date must be in the format dd/MM/yyyy.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void clearFields() {
        bookIDTextField.setText("");
        isbnTextField.setText("");
        bookTitleTextField.setText("");
        authorsTextField.setText("");
        publisherTextField.setText("");
        publicationDateTextField.setText("");
        categoriesComboBox.setSelectedIndex(0);
    }

    private void saveBooksData() {
        storage.updateBooks(books);
        JOptionPane.showMessageDialog(this, "Books data saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleAddBook() {
        if (validateFields()) {
            String bookId = bookIDTextField.getText().trim();
            String isbn = isbnTextField.getText().trim();
            String title = bookTitleTextField.getText().trim();
            String authors = authorsTextField.getText().trim();
            String publisher = publisherTextField.getText().trim();
            String publicationDate = publicationDateTextField.getText().trim();
            String categories = (String) categoriesComboBox.getSelectedItem();

            if ("All".equals(categories)) {
                JOptionPane.showMessageDialog(this, "'All' cannot be used as a category.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean bookExists = books.stream().anyMatch(book -> book.getBookId().equals(bookId));
            if (bookExists) {
                JOptionPane.showMessageDialog(this, "A book with this ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Book book = new Book(bookId, isbn, title, authors, publisher, publicationDate, categories);
            books.add(book);
            updateTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Book added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleDeleteBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow != -1) {
            String bookId = bookTable.getValueAt(selectedRow, 0).toString();
            books.removeIf(book -> book.getBookId().equals(bookId));
            updateTable();
            JOptionPane.showMessageDialog(this, "Book deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a book to delete.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleSaveBooks() {
        saveBooksData();
    }

    private void handleClearAll() {
        clearFields();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            // Implement search functionality here
        } else if (e.getSource() == addBookButton) {
            handleAddBook();
        } else if (e.getSource() == deleteBookButton) {
            handleDeleteBook();
        } else if (e.getSource() == saveButton) {
            handleSaveBooks();
        } else if (e.getSource() == clearAllButton) {
            handleClearAll();
        } else if (e.getSource() == cancelButton) {
            dispose();
        }
    }

    public static void main(String[] args) {
        LinkedListStorage storage = new LinkedListStorage();
        new BookList(storage);
    }
}