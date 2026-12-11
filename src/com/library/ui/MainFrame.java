package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private Library library;
    private DefaultTableModel tableModel;
    private JTable table;

    private JComboBox<String> typeComboBox;
    private JTextField idField;
    private JTextField titleField;
    private JTextField authorOrIssueField;
    private JTextField yearField;
    private JTextField genreField;
    private JTextField searchField;

    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton clearButton;
    private JButton borrowButton;
    private JButton returnButton;

    public MainFrame() {
        this.library = new Library();
        this.setTitle("Library Manager");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(950, 520);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(10, 10));

        ImageIcon image = new ImageIcon("LOGO.png");
        this.setIconImage(image.getImage());

        initFormPanel();
        initTablePanel();
        initButtonPanel();
        initListeners();

        refreshTable(this.library.getAll());
        this.setVisible(true);
    }

    private void initFormPanel() {
        JPanel formPanel = new JPanel(new GridLayout(2, 7, 8, 8));

        this.typeComboBox = new JComboBox<>(new String[]{"Book", "Magazine"});
        this.idField = new JTextField();
        this.titleField = new JTextField();
        this.authorOrIssueField = new JTextField();
        this.yearField = new JTextField();
        this.genreField = new JTextField();
        this.searchField = new JTextField();

        formPanel.add(new JLabel("Type:"));
        formPanel.add(new JLabel("ID:"));
        formPanel.add(new JLabel("Title:"));
        formPanel.add(new JLabel("Author / Issue #:"));
        formPanel.add(new JLabel("Year:"));
        formPanel.add(new JLabel("Genre (Book):"));
        formPanel.add(new JLabel("Search:"));

        formPanel.add(this.typeComboBox);
        formPanel.add(this.idField);
        formPanel.add(this.titleField);
        formPanel.add(this.authorOrIssueField);
        formPanel.add(this.yearField);
        formPanel.add(this.genreField);
        formPanel.add(this.searchField);

        this.add(formPanel, BorderLayout.NORTH);
    }

    private void initTablePanel() {
        String[] columns = {"ID", "Type", "Title", "Details", "Year", "Status"};
        this.tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0 || columnIndex == 4) {
                    return Integer.class;
                }
                return String.class;
            }
        };
        this.table = new JTable(this.tableModel);
        this.table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(this.table);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void initButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));

        this.addButton = new JButton("Add");
        this.editButton = new JButton("Edit");
        this.deleteButton = new JButton("Delete");
        this.searchButton = new JButton("Search");
        this.clearButton = new JButton("Clear");
        this.borrowButton = new JButton("Borrow");
        this.returnButton = new JButton("Return");

        buttonPanel.add(this.addButton);
        buttonPanel.add(this.editButton);
        buttonPanel.add(this.deleteButton);
        buttonPanel.add(this.searchButton);
        buttonPanel.add(this.clearButton);
        buttonPanel.add(this.borrowButton);
        buttonPanel.add(this.returnButton);

        this.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void initListeners() {
        addButton.addActionListener(e -> handleAdd());
        editButton.addActionListener(e -> handleEdit());
        deleteButton.addActionListener(e -> handleDelete());
        searchButton.addActionListener(e -> handleSearch());
        clearButton.addActionListener(e -> {
            searchField.setText("");
            clearInputs();
            refreshTable(library.getAll());
        });
        borrowButton.addActionListener(e -> handleBorrow());
        returnButton.addActionListener(e -> handleReturn());
    }

    private void refreshTable(ArrayList<LibraryItem> items) {
        tableModel.setRowCount(0);
        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);

            String type;
            if (item instanceof Magazine) {
                type = "Magazine";
            } else {
                type = "Book";
            }

            String status;
            if (item.isBorrowed()) {
                status = "Borrowed (" + item.getBorrowerName() + ")";
            } else {
                status = "Available";
            }
            tableModel.addRow(new Object[]{item.getId(), type, item.getTitle(), item.getDetails(), item.getYear(), status});
        }
    }

    private void handleAdd() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());
            String title = titleField.getText().trim();
            String authorOrIssue = authorOrIssueField.getText().trim();
            String genre = genreField.getText().trim();

            if (title.isEmpty() || authorOrIssue.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill in all required fields.");
                return;
            }

            if (year < 1450 || year > 2026) {
                JOptionPane.showMessageDialog(this, "Please enter years between 1450 and 2026.");
                return;
            }

            String selectedType = (String) typeComboBox.getSelectedItem();
            if ("Magazine".equals(selectedType)) {
                library.add(new Magazine(id, title, year, authorOrIssue));
            } else {
                library.add(new Book(id, title, authorOrIssue, year, genre));
            }

            refreshTable(library.getAll());
            clearInputs();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID and Year must be numbers.");
        }
    }

    private void handleEdit() {
        int viewRow = table.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }

        try {
            int modelRow = table.convertRowIndexToModel(viewRow);
            int oldId = (int) tableModel.getValueAt(viewRow, 0);
            int id = Integer.parseInt(idField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());
            String title = titleField.getText().trim();
            String authorOrIssue = authorOrIssueField.getText().trim();
            String genre = genreField.getText().trim();

            if (year < 1450 || year > 2026) {
                JOptionPane.showMessageDialog(this, "Please enter years between 1450 and 2026.");
                return;
            }

            if (title.isEmpty() || authorOrIssue.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill in all required fields.");
                return;
            }

            String selectedType = (String) typeComboBox.getSelectedItem();
            if ("Magazine".equals(selectedType)) {
                library.update(oldId, new Magazine(id, title, year, authorOrIssue));
            } else {
                library.update(oldId, new Book(id, title, authorOrIssue, year, genre));
            }

            refreshTable(library.getAll());
            clearInputs();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID and Year must be numbers.");
        }
    }

    private void handleDelete() {
        int viewRow = table.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Delete selected item?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int modelRow = table.convertRowIndexToModel(viewRow);
            int id = (int) tableModel.getValueAt(modelRow, 0);
            library.remove(id);
            refreshTable(library.getAll());
        }
    }

    private void handleSearch() {
        refreshTable(library.search(searchField.getText().trim()));
    }

    private void handleBorrow() {
        int viewRow = table.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }

        String borrower = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (borrower != null && !borrower.trim().isEmpty()) {
            int modelRow = table.convertRowIndexToModel(viewRow);
            int id = (int) tableModel.getValueAt(modelRow, 0);
            for (LibraryItem item : library.getAll()) {
                if (item.getId() == id) {
                    item.borrow(borrower.trim());
                    break;
                }
            }
            refreshTable(library.getAll());
        }
    }

    private void handleReturn() {
        int viewRow = table.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }
        int modelRow = table.convertRowIndexToModel(viewRow);
        int id = (int) tableModel.getValueAt(modelRow, 0);
        for (LibraryItem item : library.getAll()) {
            if (item.getId() == id) {
                item.returnItem();
                break;
            }
        }
        refreshTable(library.getAll());
    }

    private void clearInputs() {
        typeComboBox.setSelectedIndex(0);
        idField.setText("");
        titleField.setText("");
        authorOrIssueField.setText("");
        yearField.setText("");
        genreField.setText("");
    }
}
