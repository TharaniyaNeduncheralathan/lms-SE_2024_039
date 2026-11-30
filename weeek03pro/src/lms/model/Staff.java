package lms.model;

public class Staff extends Member {

    private static final int MAX_BORROW_LIMIT = 10;

    public Staff(String memberId, String name) {
        super(memberId, name);
    }

    @Override
    public int getMaxBorrowLimit() {
        return MAX_BORROW_LIMIT;
    }
}