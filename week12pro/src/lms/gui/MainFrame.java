package lms.gui;

import lms.controller.LibraryController;
import lms.model.*;
import lms.service.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MainFrame extends JFrame {
    private final LibraryController controller = new LibraryController();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Title", "Type", "Detail", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(model);
    private final JTextField searchField = new JTextField(15);
    private final JTextField idField = new JTextField();
    private final JTextField titleField = new JTextField();
    private final JTextField detailField = new JTextField();

    private final JComboBox<String> typeBox =
            new JComboBox<>(new String[]{"Book", "DVD", "Magazine"});

    private final JComboBox<Member> memberBox = new JComboBox<>();
    private final JButton importButton =
            new JButton("Import Sample Books");
    private final JProgressBar progress = new JProgressBar(0, 100);
    private final JLabel overdueLabel = new JLabel("Overdue: 0");
    private final JLabel statusLabel = new JLabel("Ready");

    public MainFrame() throws SQLException {
        setTitle("Library Management System");
        setSize(950, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JLabel heading = new JLabel(
                "Library Management System", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel searchPanel = new JPanel();
        JButton searchButton = new JButton("Search");
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        JPanel top = new JPanel(new BorderLayout());
        top.add(heading, BorderLayout.NORTH);
        top.add(searchPanel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        JPanel left = new JPanel(new GridLayout(0, 1, 5, 5));
        left.setBorder(BorderFactory.createTitledBorder("New Item"));
        left.setPreferredSize(new Dimension(230, 0));

        JButton addButton = new JButton("Add Item");
        JButton memberButton = new JButton("New Member");
        JButton reportButton = new JButton("Loan Report");
        JButton historyButton = new JButton("Loan History");

        left.add(new JLabel("Type:"));
        left.add(typeBox);
        left.add(new JLabel("ID:"));
        left.add(idField);
        left.add(new JLabel("Title:"));
        left.add(titleField);
        left.add(new JLabel("Detail:"));
        left.add(detailField);
        left.add(addButton);
        left.add(memberButton);
        left.add(reportButton);
        left.add(historyButton);
        left.add(importButton);

        add(left, BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");

        progress.setStringPainted(true);
        progress.setPreferredSize(new Dimension(150, 20));

        bottom.add(statusLabel);
        bottom.add(overdueLabel);
        bottom.add(progress);
        bottom.add(new JLabel("Member:"));
        bottom.add(memberBox);
        bottom.add(borrowButton);
        bottom.add(returnButton);

        add(bottom, BorderLayout.SOUTH);

        addButton.addActionListener(e -> runAction(() -> {
            controller.addItem(
                    idField.getText(),
                    titleField.getText(),
                    typeBox.getSelectedItem().toString(),
                    detailField.getText()
            );
            refreshTable();
        }));

        memberButton.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Member ID:");
            if (id == null) return;
            String name = JOptionPane.showInputDialog(this, "Member Name:");
            if (name == null) return;

            runAction(() -> {
                controller.addMember(id, name);
                refreshMembers();
            });
        });

        borrowButton.addActionListener(e -> runAction(() -> {
            String itemId = selectedItem();
            Member member = (Member) memberBox.getSelectedItem();
            if (member == null) throw new IllegalArgumentException("Add a member first.");
            controller.borrow(itemId, member.getId());
            refreshTable();
        }));

        returnButton.addActionListener(e -> runAction(() -> {
            controller.giveBack(selectedItem());
            refreshTable();
        }));

        searchButton.addActionListener(e -> runAction(this::refreshTable));
        searchField.addActionListener(e -> runAction(this::refreshTable));

        reportButton.addActionListener(e -> runAction(() -> showLoans(true)));
        historyButton.addActionListener(e -> runAction(() -> showLoans(false)));

        importButton.addActionListener(e -> {
            importButton.setEnabled(false);
            progress.setValue(0);
            new ImportWorker(
                    controller, progress, importButton,
                    () -> runAction(this::refreshTable),
                    statusLabel::setText
            ).execute();
        });

        refreshMembers();
        refreshTable();

        int days = Math.max(0, Integer.getInteger("lms.loan.days", 14));
        Thread checker = new Thread(
                new OverdueChecker(controller, 2000,
                        count -> SwingUtilities.invokeLater(() ->
                                overdueLabel.setText(
                                        "Overdue (>" + days + " days): " + count))),
                "overdue-checker"
        );
        checker.setDaemon(true);
        checker.start();
    }

    private String selectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) throw new IllegalArgumentException("Select an item.");
        return model.getValueAt(table.convertRowIndexToModel(row), 0).toString();
    }

    private void refreshMembers() throws SQLException {
        memberBox.removeAllItems();
        for (Member member : controller.getMembers()) {
            memberBox.addItem(member);
        }
    }

    private void refreshTable() throws SQLException {
        model.setRowCount(0);
        String filter = searchField.getText().toLowerCase();

        for (Item item : controller.getItems()) {
            if (!item.getId().toLowerCase().contains(filter)
                    && !item.getTitle().toLowerCase().contains(filter)) {
                continue;
            }

            model.addRow(new Object[]{
                    item.getId(), item.getTitle(),
                    item.getType(), item.getDetail(),
                    controller.isBorrowed(item.getId()) ? "On loan" : "Available"
            });
        }
    }

    private void showLoans(boolean onlyOpen) throws SQLException {
        StringBuilder text = new StringBuilder();

        for (Loan loan : controller.getLoans()) {
            if (onlyOpen && loan.getReturnedAt() != null) continue;

            text.append("Item: ").append(loan.getItemId())
                    .append(" | Member: ").append(loan.getMemberId())
                    .append(" | Borrowed: ").append(loan.getBorrowedAt())
                    .append(" | Returned: ")
                    .append(loan.getReturnedAt() == null
                            ? "Not returned" : loan.getReturnedAt())
                    .append("\n");
        }

        JTextArea area = new JTextArea(
                text.length() == 0 ? "No loans found." : text.toString(),
                15, 55);
        area.setEditable(false);

        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                onlyOpen ? "Loan Report" : "Loan History",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void runAction(Action action) {
        try {
            action.run();
            statusLabel.setText("Operation completed");
        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @FunctionalInterface
    private interface Action {
        void run() throws Exception;
    }
}