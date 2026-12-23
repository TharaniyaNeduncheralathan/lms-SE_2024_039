package lms.gui;

import lms.model.*;
import lms.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class LibraryFrame extends JFrame {

    private final Library library;

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{"ID", "Title", "Type", "Detail", "Status", "Borrower"},
                    0
            ) {
                @Override
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    private final JTextField searchField = new JTextField(15);

    private final JComboBox<Member> memberBox = new JComboBox<>();

    private final JComboBox<String> typeBox =
            new JComboBox<>(new String[]{"Book", "DVD", "Magazine"});

    private final JTextField idField = new JTextField(10);
    private final JTextField titleField = new JTextField(10);
    private final JTextField detailField = new JTextField(10);

    public LibraryFrame(Library library) {

        super("Library Management System");

        this.library = library;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(950, 520);

        setLayout(new BorderLayout(8, 8));

        JLabel heading = new JLabel(
                "Library Management System",
                SwingConstants.CENTER
        );

        heading.setFont(
                heading.getFont().deriveFont(Font.BOLD, 18f)
        );

        JButton searchBtn = new JButton("Search");

        searchBtn.addActionListener(e ->
                refresh(library.search(searchField.getText()))
        );

        JButton showAll = new JButton("Show All");

        showAll.addActionListener(e ->
                refresh(library.allItems())
        );

        JPanel top = new JPanel(new FlowLayout());

        top.add(new JLabel("Search:"));
        top.add(searchField);
        top.add(searchBtn);
        top.add(showAll);

        JPanel north = new JPanel(new BorderLayout());

        north.add(heading, BorderLayout.NORTH);
        north.add(top, BorderLayout.CENTER);

        add(north, BorderLayout.NORTH);

        add(buildAddPanel(), BorderLayout.WEST);

        add(new JScrollPane(table), BorderLayout.CENTER);

        add(buildBottom(), BorderLayout.SOUTH);

        reloadMembers();

        refresh(library.allItems());
    }
    private JPanel buildAddPanel() {

        JPanel p = new JPanel(new GridLayout(0, 2, 4, 6));

        p.setBorder(
                BorderFactory.createTitledBorder("New Item")
        );

        p.add(new JLabel("Type:"));
        p.add(typeBox);

        p.add(new JLabel("ID:"));
        p.add(idField);

        p.add(new JLabel("Title:"));
        p.add(titleField);

        p.add(new JLabel("Detail:"));
        p.add(detailField);

        p.add(new JLabel());

        JButton add = new JButton("Add Item");

        add.addActionListener(e -> addItem());

        p.add(add);

        JPanel wrap = new JPanel(new BorderLayout());

        wrap.add(p, BorderLayout.NORTH);

        return wrap;
    }
    private JPanel buildBottom() {

        JButton borrow = new JButton("Borrow");

        JButton ret = new JButton("Return");

        JButton report = new JButton("Loan Report");

        JButton available = new JButton("Available Items");

        JButton extra = new JButton("Borrowed Titles");

        borrow.addActionListener(e -> borrowSelected());

        ret.addActionListener(e -> returnSelected());

        report.addActionListener(e -> showLoanReport());

        available.addActionListener(e ->
                refresh(library.availableItems())
        );

        extra.addActionListener(e -> showBorrowedTitles());

        JPanel p = new JPanel(new FlowLayout());

        p.add(new JLabel("Member:"));
        p.add(memberBox);

        p.add(borrow);
        p.add(ret);
        p.add(report);
        p.add(available);
        p.add(extra);

        return p;
    }
    private void addItem() {

        try {

            String id = idField.getText().trim();

            String title = titleField.getText().trim();

            String detail = detailField.getText().trim();

            if (id.isEmpty() || title.isEmpty() || detail.isEmpty()) {
                throw new IllegalArgumentException(
                        "Please fill all fields"
                );
            }

            String type = (String) typeBox.getSelectedItem();

            LibraryItem item;

            switch (type) {

                case "Book":
                    item = new Book(id, title, detail);
                    break;

                case "DVD":
                    item = new DVD(
                            id,
                            title,
                            Integer.parseInt(detail)
                    );
                    break;

                case "Magazine":
                    item = new Magazine(id, title, detail);
                    break;

                default:
                    throw new IllegalArgumentException("Invalid type");
            }

            library.addItem(item);

            refresh(library.allItems());

            idField.setText("");
            titleField.setText("");
            detailField.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "Item added successfully"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    private void reloadMembers() {

        memberBox.removeAllItems();

        for (Member member : library.allMembers()) {
            memberBox.addItem(member);
        }
    }


    private void borrowSelected() {

        try {

            int row = table.getSelectedRow();

            if (row == -1) {
                throw new IllegalStateException(
                        "Please select an item"
                );
            }

            Member member = (Member) memberBox.getSelectedItem();

            if (member == null) {
                throw new IllegalStateException(
                        "No member available"
                );
            }

            String itemId = tableModel.getValueAt(row, 0).toString();

            library.borrow(itemId, member.getMemberId());

            refresh(library.allItems());

        } catch (Exception ex) {

            showError(ex);
        }
    }

    private void returnSelected() {

        try {

            int row = table.getSelectedRow();

            if (row == -1) {
                throw new IllegalStateException(
                        "Please select an item"
                );
            }

            String itemId = tableModel.getValueAt(row, 0).toString();

            library.giveBack(itemId);

            refresh(library.allItems());

        } catch (Exception ex) {

            showError(ex);
        }
    }
    private void showLoanReport() {

        Map<String, Long> report = library.loansPerMember();

        StringBuilder sb = new StringBuilder();

        sb.append("Loans Per Member\n\n");

        if (report.isEmpty()) {
            sb.append("No borrowed items.");
        } else {
            report.forEach((name, count) -> sb.append(name).append(" : ").append(count).append("\n"));
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "Loan Report", JOptionPane.INFORMATION_MESSAGE);
    }
    private void showBorrowedTitles() {

        List<String> titles = library.borrowedTitlesSorted();

        String message = titles.isEmpty()
                ? "No borrowed items."
                : String.join("\n", titles);

        JOptionPane.showMessageDialog(this, message, "Borrowed Titles (Sorted)", JOptionPane.INFORMATION_MESSAGE);
    }
    private void refresh(List<LibraryItem> items) {

        tableModel.setRowCount(0);

        for (LibraryItem item : items) {

            String status = item.isBorrowed() ? "Borrowed" : "Available";

            String borrower;
            if (!item.isBorrowed()) borrower = "-";
            else borrower = item.getBorrower().getName();

            tableModel.addRow(new Object[]{
                    item.getId(),
                    item.getTitle(),
                    item.getType(),
                    item.getDetail(),
                    status,
                    borrower
            });
        }
    }
    private void showError(Exception ex) {

        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE
        );
    }
}