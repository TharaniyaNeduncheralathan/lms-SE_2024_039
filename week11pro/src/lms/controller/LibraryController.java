package lms.controller;

import lms.dao.ItemDAO;
import lms.dao.MemberDAO;
import lms.dao.LoanDAO;
import lms.model.*;
import lms.services.Library;

import java.util.List;

public class LibraryController {

    private final Library library;
    private final ItemDAO itemDAO;
    private final MemberDAO memberDAO;
    private final LoanDAO loanDAO;

    public LibraryController(
            Library library,
            ItemDAO itemDAO,
            MemberDAO memberDAO,
            LoanDAO loanDAO
    ) {
        this.library = library;
        this.itemDAO = itemDAO;
        this.memberDAO = memberDAO;
        this.loanDAO = loanDAO;
    }

    // Load saved data when application starts
    public void loadFromDatabase() {

        for (LibraryItem item : itemDAO.findAll()) {
            library.addItem(item);
        }

        for (Member member : memberDAO.findAll()) {
            library.addMember(member);
        }

        for (LoanDAO.OpenLoan loan : loanDAO.findOpenLoans()) {
            library.borrowItem(
                    loan.itemId(),
                    loan.memberId()
            );
        }
    }

    // Add item to database and memory
    public void addItem(
            String type,
            String id,
            String title,
            String detail
    ) {

        LibraryItem item;

        switch (type.toUpperCase()) {

            case "BOOK":
                item = new Book(id, title, detail);
                break;

            case "DVD":
                item = new DVD(
                        id,
                        title,
                        Integer.parseInt(detail)
                );
                break;

            case "MAGAZINE":
                item = new Magazine(id, title, detail);
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid item type: " + type
                );
        }

        // Save first
        itemDAO.insert(item);

        // Add to memory
        library.addItem(item);
    }

    // Add member to database and memory
    public void addMember(
            String type,
            String id,
            String name
    ) {

        Member member;

        switch (type.toUpperCase()) {

            case "STUDENT":
                member = new Student(id, name);
                break;

            case "STAFF":
                member = new Staff(id, name);
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid member type: " + type
                );
        }

        memberDAO.insert(member);
        library.addMember(member);
    }

    // Borrow an item
    public void borrow(
            String itemId,
            String memberId
    ) {

        library.borrowItem(itemId, memberId);

        try {
            loanDAO.recordLoan(itemId, memberId);

        } catch (RuntimeException e) {

            // Undo memory change if database fails
            library.returnItem(itemId);

            throw e;
        }
    }

    // Return an item
    public void giveBack(String itemId) {

        library.returnItem(itemId);

        try {
            loanDAO.recordReturn(itemId);

        } catch (RuntimeException e) {

            // Restore the borrowed state if database fails
            LibraryItem item = library.findItemById(itemId);

            if (item != null) {
                item.setBorrowed(true);
            }

            throw e;
        }
    }

    // Loan history
    public List<LoanDAO.LoanHistory> loanHistory() {
        return loanDAO.history();
    }

    // Get all items
    public List<LibraryItem> getItems() {
        return library.getItems();
    }

    // Get all members
    public List<Member> getMembers() {
        return library.getMembers();
    }

    // Find item
    public LibraryItem findItemById(String id) {
        return library.findItemById(id);
    }

    // Find member
    public Member findMemberById(String id) {
        return library.findMemberById(id);
    }
}