package lms;
//Main class//
import model.*;
import service.Library;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();


        Book book = new Book("B001", "Clean Code", "Robert C. Martin");

        DVD dvd = new DVD("D001", "Introduction to Algorithms", 120);

        Magazine magazine = new Magazine("M001", "Software Weekly", 42);


        library.addItem(book);
        library.addItem(dvd);
        library.addItem(magazine);


        Member student = new Member("S001", "Nadeesha Perera", 3);

        Member staff = new Member("ST001", "Mr. Kasun Silva", 10);


        library.addMember(student);
        library.addMember(staff);


        int daysLate = 3;

        System.out.println(book.getTitle() + ": " + book.calculateLateFee(daysLate));

        System.out.println(dvd.getTitle() + ": " + dvd.calculateLateFee(daysLate));

        System.out.println(magazine.getTitle() + ": " + magazine.calculateLateFee(daysLate));

        library.lend(book, student);
        library.lend(book, staff);
        library.lend(dvd, staff);
        library.lend(magazine, staff);


        System.out.println("Reservations");

        library.reserveIfPossible(book, staff);
        library.reserveIfPossible(dvd, staff);
        System.out.println("Members ranked by activity ");

        library.printMembersByActivity();
    }
}