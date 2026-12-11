package lms.model;

public class Book extends LibraryItem {

    private final String author;
    private Member reservedBy;

    public Book(String id, String title, String author) {

        super(id, title);

        this.author = author;
        this.reservedBy = null;
    }

    public String getAuthor() {
        return author;
    }

    public void reserve(Member member) {
        reservedBy = member;
    }

    public void cancelReservation() {
        reservedBy = null;
    }

    public boolean isReserved() {
        return reservedBy != null;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 10.0;
    }
}