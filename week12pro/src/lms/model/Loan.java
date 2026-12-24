package lms.model;

public class Loan {
    private final int id;
    private final String itemId, memberId, borrowedAt, returnedAt;

    public Loan(int id, String itemId, String memberId,
                String borrowedAt, String returnedAt) {
        this.id = id;
        this.itemId = itemId;
        this.memberId = memberId;
        this.borrowedAt = borrowedAt;
        this.returnedAt = returnedAt;
    }

    public int getId() { return id; }
    public String getItemId() { return itemId; }
    public String getMemberId() { return memberId; }
    public String getBorrowedAt() { return borrowedAt; }
    public String getReturnedAt() { return returnedAt; }
}