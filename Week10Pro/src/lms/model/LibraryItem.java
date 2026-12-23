package lms.model;

public abstract class LibraryItem {

    private final String id;
    private final String title;

    private Member borrower;

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Member getBorrower() {
        return borrower;
    }

    public boolean isBorrowed() {
        return borrower != null;
    }

    public void borrow(Member m) {
        this.borrower = m;
    }

    public void giveBack() {
        this.borrower = null;
    }

    public abstract String getType();

    public abstract String getDetail();
}