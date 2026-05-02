package LIBMS.ui;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.models.Admin;
import LIBMS.models.Student;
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
import java.util.LinkedList;
import java.util.Random;

public class StudentManagementPage extends JFrame implements ActionListener {
    private final JLabel titleLabel;
    private final JLabel studentIDLabel, studentNameLabel, dateLabel;
    private final JTextField studentIDTextField, studentNameTextField, dateTextField;
    private final JButton searchButton, addStudentButton, removeStudentButton, saveButton, cancelButton, clearAllButton, calculateTimeButton;
    private final JTable studentTable;
    private final DefaultTableModel tableModel;

    private final LinkedListStorage storage;
    private final UserService userService;
    private final Admin admin;
    private TableRowSorter<DefaultTableModel> sorter;

    public StudentManagementPage(Admin admin, LinkedListStorage storage) {
        this.storage = storage;
        this.userService = new UserService(storage);
        this.admin = admin;

        setTitle("Student Management Page");
        setSize(832, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        titleLabel = new JLabel("Student Management Page");
        titleLabel.setBounds(320, 10, 200, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        studentIDLabel = new JLabel("Student ID:");
        studentIDLabel.setBounds(10, 40, 100, 20);
        add(studentIDLabel);
        studentIDTextField = new JTextField();
        studentIDTextField.setBounds(120, 40, 150, 20);
        add(studentIDTextField);

        studentNameLabel = new JLabel("Student Name:");
        studentNameLabel.setBounds(10, 70, 100, 20);
        add(studentNameLabel);
        studentNameTextField = new JTextField();
        studentNameTextField.setBounds(120, 70, 150, 20);
        add(studentNameTextField);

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

        addStudentButton = new JButton("Add Student");
        addStudentButton.setBounds(140, 135, 120, 20);
        addStudentButton.addActionListener(this);
        add(addStudentButton);

        removeStudentButton = new JButton("Remove Student");
        removeStudentButton.setBounds(270, 135, 150, 20);
        removeStudentButton.addActionListener(this);
        add(removeStudentButton);

        clearAllButton = new JButton("Clear All");
        clearAllButton.setBounds(430, 135, 120, 20);
        clearAllButton.addActionListener(this);
        add(clearAllButton);

        calculateTimeButton = new JButton("Calculate Times");
        calculateTimeButton.setBounds(650, 135, 160, 20);
        calculateTimeButton.addActionListener(this);
        add(calculateTimeButton);

        String[] columns = {"Student ID", "Student Name", "Student Email", "Password", "Date Added"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        studentTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBounds(10, 175, 800, 350);
        add(scrollPane);

        // Center-align table cell contents
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        TableColumnModel columnModel = studentTable.getColumnModel();
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        // Add tooltip for cells with long text
        studentTable.setToolTipText(""); // Ensure tooltips work
        studentTable.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = studentTable.rowAtPoint(e.getPoint());
                int col = studentTable.columnAtPoint(e.getPoint());
                String toolTipText = (String) studentTable.getValueAt(row, col);
                if (toolTipText != null && !toolTipText.isEmpty()) {
                    studentTable.setToolTipText(toolTipText);
                } else {
                    studentTable.setToolTipText(""); // No tooltip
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

        loadStudentData();

        setVisible(true);
    }

    private void loadStudentData() {
        LinkedList<Student> students = userService.getAllStudents();
        tableModel.setRowCount(0);
        for (Student student : students) {
            tableModel.addRow(new Object[]{student.getStudentId(), student.getStudentName(), student.getStudentEmail(), student.getPassword(), student.getStudentDateAdded()});
        }
        sorter = new TableRowSorter<>(tableModel);
        studentTable.setRowSorter(sorter);
    }

    private void searchStudents() {
        String idQuery = studentIDTextField.getText().trim().toLowerCase();
        String nameQuery = studentNameTextField.getText().trim().toLowerCase();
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

    private void addStudent() {
        String studentId = studentIDTextField.getText().trim();
        String studentName = studentNameTextField.getText().trim();

        if (!isValidStudentId(studentId)) {
            JOptionPane.showMessageDialog(this, "Student ID must be exactly 5 digits long.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isValidStudentName(studentName)) {
            JOptionPane.showMessageDialog(this, "Student Name must contain only alphabetic characters.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (studentId.isEmpty() || studentName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Student ID and Student Name must be filled to add a student.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String studentEmail = studentId + "@ucsiuniversity.edu.my";
        String password = generateRandomPassword();
        String dateAdded = new SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date());

        Student newStudent = new Student(studentId, studentName, studentEmail, password, dateAdded);
        userService.addStudent(newStudent);
        tableModel.addRow(new Object[]{studentId, studentName, studentEmail, password, dateAdded});
        JOptionPane.showMessageDialog(this, "Student added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean isValidStudentId(String studentId) {
        return studentId.matches("\\d{5}");
    }

    private boolean isValidStudentName(String studentName) {
        return studentName.matches("[a-zA-Z ]+");
    }

    private void removeStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to remove.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String studentId = tableModel.getValueAt(selectedRow, 0).toString();
        userService.removeStudent(studentId);
        tableModel.removeRow(selectedRow);
        JOptionPane.showMessageDialog(this, "Student removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void saveStudentData() {
        LinkedList<Student> updatedStudents = new LinkedList<>();
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String studentId = tableModel.getValueAt(i, 0).toString();
            String studentName = tableModel.getValueAt(i, 1).toString();
            String studentEmail = tableModel.getValueAt(i, 2).toString();
            String password = tableModel.getValueAt(i, 3).toString();
            String dateAdded = tableModel.getValueAt(i, 4).toString();

            Student student = new Student(studentId, studentName, studentEmail, password, dateAdded);
            updatedStudents.add(student);
        }

        storage.updateStudents(updatedStudents);
        JOptionPane.showMessageDialog(this, "Student data saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearAllFields() {
        studentIDTextField.setText("");
        studentNameTextField.setText("");
        dateTextField.setText("");
        sorter.setRowFilter(null); // Reset the search filter
    }

    private String generateRandomPassword() {
        Random random = new Random();
        int password = 100 + random.nextInt(900);
        return Integer.toString(password);
    }

    private void calculateTimes() {
        // Measure time for adding 100 students
        long startTime = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            String studentId = String.format("%05d", i);
            String studentName = "Student" + i;
            String studentEmail = studentId + "@ucsiuniversity.edu.my";
            String password = generateRandomPassword();
            String dateAdded = new SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date());
            Student newStudent = new Student(studentId, studentName, studentEmail, password, dateAdded);
            userService.addStudent(newStudent);
        }
        long endTime = System.nanoTime();
        long timeFor100Additions = endTime - startTime;
    
        // Measure time for adding 150 students
        startTime = System.nanoTime();
        for (int i = 0; i < 150; i++) {
            String studentId = String.format("%05d", i + 100);
            String studentName = "Student" + (i + 100);
            String studentEmail = studentId + "@ucsiuniversity.edu.my";
            String password = generateRandomPassword();
            String dateAdded = new SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date());
            Student newStudent = new Student(studentId, studentName, studentEmail, password, dateAdded);
            userService.addStudent(newStudent);
        }
        endTime = System.nanoTime();
        long timeFor150Additions = endTime - startTime;
    
        // Measure time for removing 100 students
        startTime = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            String studentId = String.format("%05d", i);
            userService.removeStudent(studentId);
        }
        endTime = System.nanoTime();
        long timeFor100Removals = endTime - startTime;
    
        // Measure time for removing 150 students
        startTime = System.nanoTime();
        for (int i = 0; i < 150; i++) {
            String studentId = String.format("%05d", i + 100);
            userService.removeStudent(studentId);
        }
        endTime = System.nanoTime();
        long timeFor150Removals = endTime - startTime;
    
        // Show the result in a new window
        showResults(timeFor100Additions, timeFor150Additions, timeFor100Removals, timeFor150Removals);
    }
    
    private void showResults(long timeFor100Additions, long timeFor150Additions, long timeFor100Removals, long timeFor150Removals) {
        JDialog resultDialog = new JDialog(this, "Time Calculation Results", true);
        resultDialog.setSize(400, 275);
        resultDialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
    
        // Custom Font
        Font labelFont = new Font("Arial", Font.PLAIN, 12);
    
        // Title Label
        JLabel titleLabel = new JLabel("Performance Metrics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        resultDialog.add(titleLabel, gbc);
    
        // Time Results
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JLabel label100Additions = new JLabel("Time to add 100 students:");
        label100Additions.setFont(labelFont);
        resultDialog.add(label100Additions, gbc);
    
        gbc.gridx = 1;
        JLabel result100Additions = new JLabel(timeFor100Additions + " ns");
        result100Additions.setFont(labelFont);
        resultDialog.add(result100Additions, gbc);
    
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel label150Additions = new JLabel("Time to add 150 students:");
        label150Additions.setFont(labelFont);
        resultDialog.add(label150Additions, gbc);
    
        gbc.gridx = 1;
        JLabel result150Additions = new JLabel(timeFor150Additions + " ns");
        result150Additions.setFont(labelFont);
        resultDialog.add(result150Additions, gbc);
    
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel label100Removals = new JLabel("Time to remove 100 students:");
        label100Removals.setFont(labelFont);
        resultDialog.add(label100Removals, gbc);
    
        gbc.gridx = 1;
        JLabel result100Removals = new JLabel(timeFor100Removals + " ns");
        result100Removals.setFont(labelFont);
        resultDialog.add(result100Removals, gbc);
    
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel label150Removals = new JLabel("Time to remove 150 students:");
        label150Removals.setFont(labelFont);
        resultDialog.add(label150Removals, gbc);
    
        gbc.gridx = 1;
        JLabel result150Removals = new JLabel(timeFor150Removals + " ns");
        result150Removals.setFont(labelFont);
        resultDialog.add(result150Removals, gbc);
    
        // OK Button
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton okButton = new JButton("OK");
        okButton.setFont(new Font("Arial", Font.BOLD, 12));
        okButton.setPreferredSize(new Dimension(60, 25));
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultDialog.dispose();
            }
        });
        resultDialog.add(okButton, gbc);
    
        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            searchStudents();
        } else if (e.getSource() == addStudentButton) {
            addStudent();
        } else if (e.getSource() == removeStudentButton) {
            removeStudent();
        } else if (e.getSource() == saveButton) {
            saveStudentData();
        } else if (e.getSource() == clearAllButton) {
            clearAllFields();
        } else if (e.getSource() == calculateTimeButton) {
            calculateTimes();
        } else if (e.getSource() == cancelButton) {
            new AdminPage(admin, storage).setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        // Create mock admin and storage
        Admin mockAdmin = new Admin("10000", "Admin User", "admin@ucsiuniversity.edu.my", "adminpass", "01/01/2024");
        LinkedListStorage mockStorage = new LinkedListStorage();

        // Launch the StudentManagementPage
        SwingUtilities.invokeLater(() -> new StudentManagementPage(mockAdmin, mockStorage).setVisible(true));
    }
}
