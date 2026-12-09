package lms.model;

import lms.interfaces.Reservable;

public class Book extends LibraryItem implements Reservable {

    private String author;
    private Member reservedBy;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
        this.reservedBy = null;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 10.0;
    }

    @Override
    public void reserve(Member member) {

        if (reservedBy == null) {
            reservedBy = member;

            System.out.println(title + " reserved for " + member.getName());
        }
        else {
            System.out.println(title + " is already reserved.");
        }
    }

    @Override
    public void cancelReservation() {

        if (reservedBy != null) {
            System.out.println(title + " reservation cancelled.");

            reservedBy = null;
        }
        else {
            System.out.println(title + " has no reservation.");
        }
    }

    @Override
    public boolean isReserved() {
        return reservedBy != null;
    }
}