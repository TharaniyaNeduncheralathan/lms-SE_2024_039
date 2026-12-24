package lms.gui;

import lms.controller.LibraryController;
import lms.dao.LoanDAO;
import lms.exception.DataAccessException;
import lms.model.LibraryItem;
import lms.model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private final LibraryController controller;

    private final DefaultTableModel tableModel;
    private final JTable itemTable;

    private final JComboBox<String> typeCombo;
    private final JTextField idField;
    private final JTextField titleField;
    private final JTextField detailField;
    private final JTextField searchField;

    private final JComboBox<Member> memberCombo;

    public MainFrame(LibraryController controller) {

        this.controller = controller;

        setTitle("Library Management System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main layout
        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel heading =
                new JLabel("Library Management System",
                        SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        add(heading, BorderLayout.NORTH);

        // Left panel
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(
                leftPanel, BoxLayout.Y_AXIS));

        leftPanel.setBorder(
                BorderFactory.createTitledBorder("Library"));

        typeCombo = new JComboBox<>(
                new String[]{"Book", "DVD", "Magazine"});

        idField = new JTextField(15);
        titleField = new JTextField(15);
        detailField = new JTextField(15);

        JButton addButton = new JButton("Add Item");
        JButton memberButton = new JButton("New Member...");
        JButton historyButton = new JButton("Loan History");
        JButton reportButton = new JButton("Loan Report");

        leftPanel.add(new JLabel("Type:"));
        leftPanel.add(typeCombo);

        leftPanel.add(new JLabel("ID:"));
        leftPanel.add(idField);

        leftPanel.add(new JLabel("Title:"));
        leftPanel.add(titleField);

        leftPanel.add(new JLabel("Detail:"));
        leftPanel.add(detailField);

        leftPanel.add(addButton);
        leftPanel.add(memberButton);
        leftPanel.add(reportButton);
        leftPanel.add(historyButton);

        add(leftPanel, BorderLayout.WEST);

        // Table
        tableModel = new DefaultTableModel(
                new String[]{
                        "ID", "Title", "Type", "Detail", "Status"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        itemTable = new JTable(tableModel);
        itemTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(itemTable), BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new FlowLayout());

        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");

        memberCombo = new JComboBox<>();

        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");

        bottomPanel.add(new JLabel("Search:"));
        bottomPanel.add(searchField);
        bottomPanel.add(searchButton);

        bottomPanel.add(new JLabel("Member:"));
        bottomPanel.add(memberCombo);
        bottomPanel.add(borrowButton);
        bottomPanel.add(returnButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button events
        addButton.addActionListener(e -> addItem());
        memberButton.addActionListener(e -> addMember());
        historyButton.addActionListener(e -> showHistory());
        reportButton.addActionListener(e -> showReport());

        searchButton.addActionListener(e -> refreshItems());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());

        refreshItems();
        refreshMembers();
    }

    private void addItem() {

        try {
            controller.addItem(
                    (String) typeCombo.getSelectedItem(),
                    idField.getText().trim(),
                    titleField.getText().trim(),
                    detailField.getText().trim()
            );

            refreshItems();

            idField.setText("");
            titleField.setText("");
            detailField.setText("");

        } catch (RuntimeException e) {
            showError(e);
        }
    }

    private void addMember() {

        JComboBox<String> type =
                new JComboBox<>(new String[]{"STUDENT", "STAFF"});

        JTextField id = new JTextField();
        JTextField name = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));

        panel.add(new JLabel("Type:"));
        panel.add(type);

        panel.add(new JLabel("ID:"));
        panel.add(id);

        panel.add(new JLabel("Name:"));
        panel.add(name);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "New Member",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                controller.addMember(
                        (String) type.getSelectedItem(),
                        id.getText().trim(),
                        name.getText().trim()
                );

                refreshMembers();

            } catch (RuntimeException e) {
                showError(e);
            }
        }
    }

    private void borrowItem() {

        int row = itemTable.getSelectedRow();

        if (row < 0) {
            showMessage("Select an item first");
            return;
        }

        Member member = (Member) memberCombo.getSelectedItem();

        if (member == null) {
            showMessage("Select a member");
            return;
        }

        String itemId =
                tableModel.getValueAt(row, 0).toString();

        try {
            controller.borrow(itemId, member.getId());
            refreshItems();

        } catch (RuntimeException e) {
            showError(e);
        }
    }

    private void returnItem() {

        int row = itemTable.getSelectedRow();

        if (row < 0) {
            showMessage("Select an item first");
            return;
        }

        String itemId =
                tableModel.getValueAt(row, 0).toString();

        try {
            controller.giveBack(itemId);
            refreshItems();

        } catch (RuntimeException e) {
            showError(e);
        }
    }

    private void showHistory() {

        try {
            List<LoanDAO.LoanHistory> history =
                    controller.loanHistory();

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{
                            "Borrowed At",
                            "Item",
                            "Member",
                            "Returned At"
                    }, 0
            );

            for (LoanDAO.LoanHistory row : history) {
                model.addRow(new Object[]{
                        row.borrowedAt(),
                        row.itemTitle(),
                        row.memberName(),
                        row.returnedAt()
                });
            }

            JTable table = new JTable(model);

            JScrollPane scroll = new JScrollPane(table);
            scroll.setPreferredSize(new Dimension(750, 350));

            JOptionPane.showMessageDialog(
                    this,
                    scroll,
                    "Loan History",
                    JOptionPane.PLAIN_MESSAGE
            );

        } catch (DataAccessException e) {
            showError(e);
        }
    }

    private void showReport() {
        showHistory();
    }

    private void refreshItems() {

        tableModel.setRowCount(0);

        String search =
                searchField.getText().trim().toLowerCase();

        for (LibraryItem item : controller.getItems()) {

            if (!item.getTitle().toLowerCase().contains(search)
                    && !item.getId().toLowerCase().contains(search)) {
                continue;
            }

            tableModel.addRow(new Object[]{
                    item.getId(),
                    item.getTitle(),
                    item.getClass().getSimpleName(),
                    item.getDetails(),
                    item.isBorrowed() ? "On loan" : "Available"
            });
        }
    }

    private void refreshMembers() {

        memberCombo.removeAllItems();

        for (Member member : controller.getMembers()) {
            memberCombo.addItem(member);
        }
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}