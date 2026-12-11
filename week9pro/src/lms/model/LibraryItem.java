package lms.model;

import lms.exception.ItemNotAvailableException;

public abstract class LibraryItem implements Loanable {

    protected String id;
    protected String title;
    protected boolean isBorrowed;
    protected Member borrowedBy;

    public LibraryItem(String id, String title) {

        this.id = id;
        this.title = title;
        this.isBorrowed = false;
        this.borrowedBy = null;
    }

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
        return borrowedBy;
    }

    @Override
    public void loan(Member member)
            throws ItemNotAvailableException {

        if (isBorrowed) {
            throw new ItemNotAvailableException(
                    title + " is already on loan."
            );
        }

        if (member.getBorrowedCount()
                >= member.getMaxBorrowLimit()) {

            throw new ItemNotAvailableException(
                    member.getName() +
                            " has reached the borrowing limit."
            );
        }

        isBorrowed = true;
        borrowedBy = member;

        member.incrementBorrowedCount();
    }

    @Override
    public void returnItem()
            throws ItemNotAvailableException {

        if (!isBorrowed) {
            throw new ItemNotAvailableException(title + " is not on loan.");
        }

        borrowedBy.decrementBorrowedCount();

        borrowedBy = null;
        isBorrowed = false;
    }

    public abstract double calculateLateFee(int daysLate);
}