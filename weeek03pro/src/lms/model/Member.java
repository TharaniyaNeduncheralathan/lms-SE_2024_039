package lms.model;

public abstract class Member {

    private String memberId;
    private String name;
    private int borrowedCount;

    public Member(String memberId, String name) {
        setMemberId(memberId);
        setName(name);
        setBorrowedCount(0);
    }
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public abstract int getMaxBorrowLimit();

    public void setMemberId(String memberId) {
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("Member ID cannot be blank");
        }

        this.memberId = memberId;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        this.name = name;
    }

    public void setBorrowedCount(int borrowedCount) {
        if (borrowedCount < 0) {
            throw new IllegalArgumentException("Borrowed count cannot be negative");
        }

        this.borrowedCount = borrowedCount;
    }

    public void incrementBorrowedCount() {
        setBorrowedCount(borrowedCount + 1);
    }

    public void decrementBorrowedCount() {
        if (borrowedCount > 0) {
            setBorrowedCount(borrowedCount - 1);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + memberId + "', name='" + name + "', borrowedCount=" + borrowedCount + ", limit=" + getMaxBorrowLimit() + "}";
    }
}