package lms.model;
public abstract class LibraryItem {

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
    public void loan(Member member) {
        isBorrowed = true;
        borrowedBy = member;
    }
    public void returnItem() {
        isBorrowed = false;
        borrowedBy = null;
    }
    public abstract double calculateLateFee(int daysLate);
}