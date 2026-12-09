package lms.model;

public class Staff extends Member {

    public Staff(String memberId, String name) {
        super(memberId, name);
    }

    @Override
    public int getMaxBorrowLimit() {
        return 10;
    }

    @Override
    public String getName() {
        return "Mr. " + name;
    }
}