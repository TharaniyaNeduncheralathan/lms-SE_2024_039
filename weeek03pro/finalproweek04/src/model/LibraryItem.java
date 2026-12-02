package model;
//library item class//
public abstract class LibraryItem implements Loanable {

    private String id;
    private String title;
    private boolean borrowed;
    private Member borrowedBy;

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    @Override
    public void loan(Member member) {

        if (borrowed) {
            System.out.println(title + " is already on loan.");
            return;
        }

        if (member.getBorrowedCount() >= member.getMaxBorrowLimit()) {
            System.out.println(member.getName() + " reached borrowing limit.");
            return;
        }

        borrowed = true;
        borrowedBy = member;
        member.incrementBorrowedCount();

        System.out.println(title + " loaned to " + member.getName());
    }

    @Override
    public void returnItem() {

        if (borrowed) {
            borrowed = false;

            if (borrowedBy != null) {
                borrowedBy.decrementBorrowedCount();
            }

            System.out.println(title + " returned.");
        }
    }

    public abstract double calculateLateFee(int daysLate);
}