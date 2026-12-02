package model;
//member class//
public class Member implements Comparable<Member> {

    private String memberId;
    private String name;
    private int borrowedCount;
    private int maxBorrowLimit;

    public Member(String memberId, String name, int maxBorrowLimit) {
        this.memberId = memberId;
        this.name = name;
        this.maxBorrowLimit = maxBorrowLimit;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public void incrementBorrowedCount() {
        borrowedCount++;
    }

    public void decrementBorrowedCount() {
        borrowedCount--;
    }

    @Override
    public int compareTo(Member other) {
        return Integer.compare(other.borrowedCount, this.borrowedCount);
    }
}