package lms.model;

import lms.dao.*;
import java.sql.SQLException;
import java.util.List;

public class Library {
    private final ItemDAO itemDAO = new ItemDAO();
    private final MemberDAO memberDAO = new MemberDAO();
    private final LoanDAO loanDAO = new LoanDAO();

    public synchronized void addItem(Item item) throws SQLException {
        if (itemDAO.exists(item.getId())) {
            throw new SQLException("Item ID already exists.");
        }
        itemDAO.add(item);
    }

    public synchronized boolean addItemIfAbsent(Item item)
            throws SQLException {
        if (itemDAO.exists(item.getId())) return false;
        itemDAO.add(item);
        return true;
    }

    public synchronized void addMember(Member member)
            throws SQLException {
        if (memberDAO.exists(member.getId())) {
            throw new SQLException("Member ID already exists.");
        }
        memberDAO.add(member);
    }

    public synchronized void borrow(String itemId, String memberId)
            throws SQLException {
        if (!itemDAO.exists(itemId)) {
            throw new SQLException("Item does not exist.");
        }
        if (!memberDAO.exists(memberId)) {
            throw new SQLException("Member does not exist.");
        }
        if (loanDAO.isBorrowed(itemId)) {
            throw new SQLException("Item is already borrowed.");
        }
        loanDAO.borrow(itemId, memberId);
    }

    public synchronized void giveBack(String itemId)
            throws SQLException {
        loanDAO.giveBack(itemId);
    }

    public synchronized List<Item> getItems() throws SQLException {
        return itemDAO.getAll();
    }

    public synchronized List<Member> getMembers() throws SQLException {
        return memberDAO.getAll();
    }

    public synchronized List<Loan> getLoans() throws SQLException {
        return loanDAO.getAll();
    }

    public synchronized boolean isBorrowed(String id)
            throws SQLException {
        return loanDAO.isBorrowed(id);
    }

    public synchronized int countOverdue(int days)
            throws SQLException {
        return loanDAO.countOverdue(days);
    }
}