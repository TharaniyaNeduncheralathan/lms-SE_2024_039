package lms;

import lms.dao.*;
import lms.exception.DataAccessException;
import lms.model.*;

public class DaoDemo {

    public static void main(String[] args) {

        // Use a separate database for testing
        System.setProperty(
                "lms.db.url",
                "jdbc:sqlite:dao-demo.db"
        );

        Database.init();

        ItemDAO itemDAO = new ItemDAO();
        MemberDAO memberDAO = new MemberDAO();
        LoanDAO loanDAO = new LoanDAO();

        String suffix = String.valueOf(System.nanoTime());

        String itemId = "B" + suffix;
        String memberId = "M" + suffix;

        Book book = new Book(
                itemId,
                "Head First Java",
                "Kathy Sierra"
        );

        Student student = new Student(
                memberId,
                "Amal Fernando"
        );

        // Insert item and member
        itemDAO.insert(book);
        memberDAO.insert(student);

        // Read items
        System.out.println("--- items ---");

        for (LibraryItem item : itemDAO.findAll()) {
            System.out.println(item.getTitle());
        }

        // Read members
        System.out.println("--- members ---");

        for (Member member : memberDAO.findAll()) {
            System.out.println(member.getName());
        }

        // Borrow item
        loanDAO.recordLoan(itemId, memberId);

        System.out.println(
                "--- open loans: " +
                        loanDAO.findOpenLoans().size()
        );

        // Return item
        loanDAO.recordReturn(itemId);

        System.out.println(
                "--- open loans after return: " +
                        loanDAO.findOpenLoans().size()
        );

        // Display loan history
        System.out.println("--- history (JOIN) ---");

        for (LoanDAO.LoanHistory row : loanDAO.history()) {

            System.out.println(
                    row.borrowedAt() + " | " +
                            row.itemTitle() + " | " +
                            row.memberName() + " | " +
                            row.returnedAt()
            );
        }

        // Test foreign key constraint
        System.out.println(
                "--- foreign key check: " +
                        "loan for a member that does not exist ---"
        );

        try {
            loanDAO.recordLoan(
                    itemId,
                    "UNKNOWN_MEMBER"
            );

            System.out.println(
                    "ERROR: Invalid loan was accepted!"
            );

        } catch (DataAccessException e) {
            System.out.println(
                    "Rejected: " + e.getMessage()
            );
        }
    }
}