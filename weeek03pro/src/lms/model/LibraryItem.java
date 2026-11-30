package lms.model;

import lms.exception.ItemNotAvailableException;

public abstract class LibraryItem implements Loanable {

    private String id;
    private String title;
    private boolean isBorrowed;
    private Member borrower;

    public LibraryItem(String id, String title) {
        setId(id);
        setTitle(title);

        this.isBorrowed = false;
        this.borrower = null;
    }

    // Getters

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public Member getBorrower() {
        return borrower;
    }

    // Setters

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id cannot be blank");
        }

        this.id = id;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }

        this.title = title;
    }

    // Loan an item

    @Override
    public void loan(Member member) throws ItemNotAvailableException {

        // Check whether the item is already borrowed

        if (isBorrowed) {
            throw new ItemNotAvailableException(
                    title + " is already on loan."
            );
        }

        // Check member borrowing limit

        if (member.getBorrowedCount() >= member.getMaxBorrowLimit()) {
            throw new ItemNotAvailableException(
                    member.getName() + " has reached the limit of " +
                            member.getMaxBorrowLimit() + " items."
            );
        }

        // Borrow the item

        isBorrowed = true;
        borrower = member;

        member.incrementBorrowedCount();
    }

    // Return an item

    @Override
    public void returnItem() throws ItemNotAvailableException {

        // Check whether the item is currently borrowed

        if (!isBorrowed) {
            throw new ItemNotAvailableException(
                    title + " is not on loan."
            );
        }

        // Mark item as available

        isBorrowed = false;

        // Free the borrower's borrowing slot

        if (borrower != null) {
            borrower.decrementBorrowedCount();
            borrower = null;
        }
    }

    public double calculateLateFee(int daysLate) {
        return daysLate * 10.0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', title='" + title + "', borrowed=" + isBorrowed + "}";
    }
}