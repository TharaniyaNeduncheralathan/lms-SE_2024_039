package lms.interfaces;

import lms.model.Member;

public interface Reservable {

    void reserve(Member member);

    void cancelReservation();

    boolean isReserved();
}