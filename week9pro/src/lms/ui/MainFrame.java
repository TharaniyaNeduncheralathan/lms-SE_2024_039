package lms.ui;

import lms.model.*;
import lms.services.LibraryController;
import lms.exception.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class MainFrame extends JFrame {

    private LibraryController controller;

    private JTextField txtId;
    private JTextField txtTitle;
    private JTextField txtDetail;

    private JComboBox<String> cmbType;
    private JComboBox<String> cmbMember;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel statusLabel;

    private JButton addButton;
    private JButton borrowButton;
    private JButton returnButton;

    public MainFrame(LibraryController controller) {

        this.controller = controller;

        setTitle("Library Management System");

        setSize(900, 550);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "Library Management System",
                JLabel.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        add(heading, BorderLayout.NORTH);


        // Form
        JPanel formPanel = new JPanel(
                new GridLayout(0, 2, 8, 8)
        );

        formPanel.setBorder(
                BorderFactory.createTitledBorder("Add New Item")
        );

        cmbType = new JComboBox<>(
                new String[]{"Book", "DVD", "Magazine"}
        );

        txtId = new JTextField();

        txtTitle = new JTextField();

        txtDetail = new JTextField();

        formPanel.add(new JLabel("Item Type:"));
        formPanel.add(cmbType);

        formPanel.add(new JLabel("Item ID:"));
        formPanel.add(txtId);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(txtTitle);

        formPanel.add(new JLabel("Author / Duration / Issue:"));
        formPanel.add(txtDetail);

        add(formPanel, BorderLayout.WEST);


        // Table
        tableModel = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Title",
                        "Type",
                        "Detail",
                        "Status"
                }, 0
        );

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);


        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout()
        );

        addButton = new JButton("Add Item");

        borrowButton = new JButton("Borrow");

        returnButton = new JButton("Return");

        cmbMember = new JComboBox<>();

        buttonPanel.add(addButton);

        buttonPanel.add(new JLabel("Member:"));

        buttonPanel.add(cmbMember);

        buttonPanel.add(borrowButton);

        buttonPanel.add(returnButton);


        // Status
        statusLabel = new JLabel("Ready");

        JPanel bottomPanel = new JPanel(
                new BorderLayout()
        );

        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);


        // Event listeners
        addButton.addActionListener(e -> onAdd());

        borrowButton.addActionListener(e -> onBorrow());

        returnButton.addActionListener(e -> onReturn());


        refreshMembers();

        refreshTable();

        setLocationRelativeTo(null);
    }


    // Add item
    private void onAdd() {

        try {

            String type = cmbType.getSelectedItem().toString();

            String id = txtId.getText().trim();

            String title = txtTitle.getText().trim();

            String detail = txtDetail.getText().trim();

            if (id.isEmpty() || title.isEmpty()
                    || detail.isEmpty()) {

                throw new IllegalArgumentException(
                        "Please fill all fields."
                );
            }

            controller.addItem(type, id, title, detail);

            txtId.setText("");

            txtTitle.setText("");

            txtDetail.setText("");

            refreshTable();

            statusLabel.setText("Item added successfully!");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }


    // Borrow item
    private void onBorrow() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item first.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        if (cmbMember.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a member.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        String itemId = tableModel.getValueAt(
                row, 0
        ).toString();

        String memberText =
                cmbMember.getSelectedItem().toString();

        String memberId = memberText.split(" - ")[0];

        try {

            controller.borrow(itemId, memberId);

            statusLabel.setText(
                    "Item borrowed successfully!"
            );

        } catch (ItemNotAvailableException |
                 MemberNotFoundException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Borrow Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } finally {

            refreshTable();
        }
    }


    // Return item
    private void onReturn() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item first.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        String itemId = tableModel.getValueAt(
                row, 0
        ).toString();

        try {

            controller.giveBack(itemId);

            statusLabel.setText(
                    "Item returned successfully!"
            );

        } catch (ItemNotAvailableException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Return Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } finally {

            refreshTable();
        }
    }


    // Refresh table
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (LibraryItem item : controller.getItems()) {

            String detail = "";

            if (item instanceof Book) {

                detail = ((Book) item).getAuthor();

            } else if (item instanceof DVD) {

                detail = String.valueOf(
                        ((DVD) item).getDurationMinutes()
                );

            } else if (item instanceof Magazine) {

                detail = String.valueOf(
                        ((Magazine) item).getIssueNumber()
                );
            }

            String status;

            if (item.isBorrowed()) {

                status = "On loan: " +
                        item.getBorrower().getName();

            } else {

                status = "Available";
            }

            tableModel.addRow(
                    new Object[]{
                            item.getId(),
                            item.getTitle(),
                            item.getClass().getSimpleName(),
                            detail,
                            status
                    }
            );
        }
    }


    // Refresh members
    private void refreshMembers() {

        cmbMember.removeAllItems();

        for (Member member : controller.getMembers()) {

            cmbMember.addItem(
                    member.getMemberId() + " - " +
                            member.getName()
            );
        }
    }
}