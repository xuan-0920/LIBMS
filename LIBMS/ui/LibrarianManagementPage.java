package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.models.Admin;
import LIBMS.models.Librarian;
import LIBMS.services.UserService;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableRowSorter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Random;

public class LibrarianManagementPage extends JFrame implements ActionListener {
    private final JLabel titleLabel;
    private final JLabel librarianIDLabel, librarianNameLabel, dateLabel;
    private final JTextField librarianIDTextField, librarianNameTextField, dateTextField;
    private final JButton searchButton, addLibrarianButton, removeLibrarianButton, saveButton, cancelButton, clearAllButton;
    private final JTable librarianTable;
    private final DefaultTableModel tableModel;

    private final LinkedListStorage storage;
    private final UserService userService;
    private final Admin admin;
    private TableRowSorter<DefaultTableModel> sorter;

    public LibrarianManagementPage(Admin admin, LinkedListStorage storage) {
        this.storage = storage;
        this.userService = new UserService(storage);
        this.admin = admin;

        setTitle("Librarian Management Page");
        setSize(832, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        titleLabel = new JLabel("Librarian Management Page");
        titleLabel.setBounds(320, 10, 250, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        librarianIDLabel = new JLabel("Librarian ID:");
        librarianIDLabel.setBounds(10, 40, 100, 20);
        add(librarianIDLabel);
        librarianIDTextField = new JTextField();
        librarianIDTextField.setBounds(120, 40, 150, 20);
        add(librarianIDTextField);

        librarianNameLabel = new JLabel("Librarian Name:");
        librarianNameLabel.setBounds(10, 70, 100, 20);
        add(librarianNameLabel);
        librarianNameTextField = new JTextField();
        librarianNameTextField.setBounds(120, 70, 150, 20);
        add(librarianNameTextField);

        dateLabel = new JLabel("Date Added:");
        dateLabel.setBounds(10, 100, 100, 20);
        add(dateLabel);
        dateTextField = new JTextField();
        dateTextField.setBounds(120, 100, 150, 20);
        add(dateTextField);

        searchButton = new JButton("Search");
        searchButton.setBounds(10, 135, 120, 20);
        searchButton.addActionListener(this);
        add(searchButton);

        addLibrarianButton = new JButton("Add Librarian");
        addLibrarianButton.setBounds(140, 135, 120, 20);
        addLibrarianButton.addActionListener(this);
        add(addLibrarianButton);

        removeLibrarianButton = new JButton("Remove Librarian");
        removeLibrarianButton.setBounds(270, 135, 150, 20);
        removeLibrarianButton.addActionListener(this);
        add(removeLibrarianButton);

        clearAllButton = new JButton("Clear All");
        clearAllButton.setBounds(430, 135, 120, 20);
        clearAllButton.addActionListener(this);
        add(clearAllButton);

        String[] columns = {"Librarian ID", "Librarian Name", "Librarian Email", "Password", "Date Added"};
        tableModel = new DefaultTableModel(columns, 0);
        librarianTable = new JTable(tableModel);
        librarianTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(librarianTable);
        scrollPane.setBounds(10, 175, 800, 350);
        add(scrollPane);

        // Center-align table cell contents
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        TableColumnModel columnModel = librarianTable.getColumnModel();
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        // Add tooltip for cells with long text
        librarianTable.setToolTipText(""); // Ensure tooltips work
        librarianTable.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = librarianTable.rowAtPoint(e.getPoint());
                int col = librarianTable.columnAtPoint(e.getPoint());
                String toolTipText = (String) librarianTable.getValueAt(row, col);
                if (toolTipText != null && !toolTipText.isEmpty()) {
                    librarianTable.setToolTipText(toolTipText);
                } else {
                    librarianTable.setToolTipText(""); // No tooltip
                }
            }
        });

        saveButton = new JButton("Save");
        saveButton.setBounds(595, 545, 100, 20);
        saveButton.addActionListener(this);
        add(saveButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(710, 545, 100, 20);
        cancelButton.addActionListener(this);
        add(cancelButton);

        loadLibrarianData();

        setVisible(true);
    }

    private void loadLibrarianData() {
        LinkedList<Librarian> librarians = userService.getAllLibrarians();
        tableModel.setRowCount(0);
        for (Librarian librarian : librarians) {
            Object[] row = new Object[]{
                librarian.getLibrarianId(),
                librarian.getLibrarianName(),
                librarian.getLibrarianEmail(),
                librarian.getLibrarianPassword(),
                librarian.getLibrarianDateAdded()
            };
            System.out.println("Adding row: " + Arrays.toString(row)); // Debug line
            tableModel.addRow(row);
        }
        sorter = new TableRowSorter<>(tableModel);
        librarianTable.setRowSorter(sorter);
    }

    private void searchLibrarians() {
        String idQuery = librarianIDTextField.getText().trim().toLowerCase();
        String nameQuery = librarianNameTextField.getText().trim().toLowerCase();
        String dateQuery = dateTextField.getText().trim().toLowerCase();

        RowFilter<DefaultTableModel, Object> rf = new RowFilter<DefaultTableModel, Object>() {
            @Override
            public boolean include(Entry<? extends DefaultTableModel, ? extends Object> entry) {
                boolean matchesId = idQuery.isEmpty() || entry.getStringValue(0).toLowerCase().contains(idQuery);
                boolean matchesName = nameQuery.isEmpty() || entry.getStringValue(1).toLowerCase().contains(nameQuery);
                boolean matchesDate = dateQuery.isEmpty() || entry.getStringValue(4).toLowerCase().contains(dateQuery);
                return matchesId && matchesName && matchesDate;
            }
        };

        sorter.setRowFilter(rf);
    }

    private void addLibrarian() {
        String librarianId = librarianIDTextField.getText().trim();
        String librarianName = librarianNameTextField.getText().trim();

        if (!isValidLibrarianId(librarianId)) {
            JOptionPane.showMessageDialog(this, "Librarian ID must be exactly 5 digits long.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isValidLibrarianName(librarianName)) {
            JOptionPane.showMessageDialog(this, "Librarian Name must contain only alphabetic characters.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (librarianId.isEmpty() || librarianName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Librarian ID and Librarian Name must be filled to add a librarian.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String librarianEmail = librarianId + "@ucsiuniversity.edu.my";
        String password = generateRandomPassword();
        String dateAdded = new SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date());

        Librarian newLibrarian = new Librarian(librarianId, librarianName, librarianEmail, password, dateAdded);
        userService.addLibrarian(newLibrarian);
        tableModel.addRow(new Object[]{librarianId, librarianName, librarianEmail, password, dateAdded});
        JOptionPane.showMessageDialog(this, "Librarian added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean isValidLibrarianId(String librarianId) {
        return librarianId.matches("\\d{5}");
    }

    private boolean isValidLibrarianName(String librarianName) {
        return librarianName.matches("[a-zA-Z ]+");
    }

    private void removeLibrarian() {
        int selectedRow = librarianTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a librarian to remove.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String librarianId = tableModel.getValueAt(selectedRow, 0).toString();
        userService.removeLibrarian(librarianId);
        tableModel.removeRow(selectedRow);
        JOptionPane.showMessageDialog(this, "Librarian removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void saveLibrarianData() {
        LinkedList<Librarian> updatedLibrarians = new LinkedList<>();
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String librarianId = tableModel.getValueAt(i, 0).toString();
            String librarianName = tableModel.getValueAt(i, 1).toString();
            String librarianEmail = tableModel.getValueAt(i, 2).toString();
            String password = tableModel.getValueAt(i, 3).toString();
            String dateAdded = tableModel.getValueAt(i, 4).toString();

            Librarian librarian = new Librarian(librarianId, librarianName, librarianEmail, password, dateAdded);
            updatedLibrarians.add(librarian);
        }

        storage.updateLibrarians(updatedLibrarians);
        JOptionPane.showMessageDialog(this, "Librarian data saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearAllFields() {
        librarianIDTextField.setText("");
        librarianNameTextField.setText("");
        dateTextField.setText("");
        sorter.setRowFilter(null); // Reset the search filter
    }

    private String generateRandomPassword() {
        Random random = new Random();
        int password = 100 + random.nextInt(900);
        return Integer.toString(password);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            searchLibrarians();
        } else if (e.getSource() == addLibrarianButton) {
            addLibrarian();
        } else if (e.getSource() == removeLibrarianButton) {
            removeLibrarian();
        } else if (e.getSource() == saveButton) {
            saveLibrarianData();
        } else if (e.getSource() == clearAllButton) {
            clearAllFields();
        } else if (e.getSource() == cancelButton) {
            new AdminPage(admin, storage).setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        // Create mock admin and storage
        Admin mockAdmin = new Admin("10000", "Admin User", "admin@ucsiuniversity.edu.my", "adminpass", "01/01/2024");
        LinkedListStorage mockStorage = new LinkedListStorage();

        // Launch the LibrarianManagementPage
        SwingUtilities.invokeLater(() -> new LibrarianManagementPage(mockAdmin, mockStorage).setVisible(true));
    }
}
