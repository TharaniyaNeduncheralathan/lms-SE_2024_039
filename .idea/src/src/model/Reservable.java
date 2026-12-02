package model;
//interface//
public interface Reservable {
    void reserve(Member member);
    void cancelReservation();
    boolean isReserved();
}