package lms.controller;

import lms.model.*;
import java.sql.SQLException;
import java.util.List;

public class LibraryController {
    private final Library library = new Library();

    public synchronized void addItem(
            String id, String title, String type, String detail)
            throws SQLException {

        validate(id, title);
        library.addItem(new Item(id.trim(), title.trim(), type, detail));
    }

    public synchronized boolean addSampleBook(
            String id, String title, String author)
            throws SQLException {
        return library.addItemIfAbsent(
                new Item(id, title, "Book", author)
        );
    }

    public synchronized void addMember(String id, String name)
            throws SQLException {
        validate(id, name);
        library.addMember(new Member(id.trim(), name.trim()) {
            @Override
            public String getType() {
                return "";
            }
        });
    }

    public synchronized void borrow(String itemId, String memberId)
            throws SQLException {
        library.borrow(itemId, memberId);
    }

    public synchronized void giveBack(String itemId)
            throws SQLException {
        library.giveBack(itemId);
    }

    public List<Item> getItems() throws SQLException {
        return library.getItems();
    }

    public List<Member> getMembers() throws SQLException {
        return library.getMembers();
    }

    public List<Loan> getLoans() throws SQLException {
        return library.getLoans();
    }

    public boolean isBorrowed(String id) throws SQLException {
        return library.isBorrowed(id);
    }

    public int countOverdue() {
        int days = Integer.getInteger("lms.loan.days", 14);
        try {
            return library.countOverdue(Math.max(0, days));
        } catch (SQLException e) {
            throw new IllegalStateException("Overdue check failed", e);
        }
    }

    private void validate(String id, String name) {
        if (id == null || id.isBlank() ||
                name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "ID and name/title cannot be empty.");
        }
    }
}