
package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Student;
import lms.model.Staff;
import lms.service.Library;

public class Main {

    public static void main(String[] args) {

        // Create Library
        Library library = new Library();

        // Create items
        Book book = new Book("B001", "Clean Code", "Robert C. Martin");

        DVD dvd = new DVD("D001", "Introduction to Algorithms", 120);

        Magazine magazine = new Magazine("M001", "Software Weekly", 15);

        // Add items to Library
        library.addItem(book);
        library.addItem(dvd);
        library.addItem(magazine);

        // Create members
        Student student = new Student("S001", "Nadeesha Perera");

        Staff staff = new Staff("ST001", "Kasun Silva");

        // Add members
        library.addMember(student);
        library.addMember(staff);


        // Late fees
        System.out.println("--- Late fees if 3 day(s) late ---");

        System.out.println(book.getTitle() + ": " +
                book.calculateLateFee(3));

        System.out.println(dvd.getTitle() + ": " +
                dvd.calculateLateFee(3));

        System.out.println(magazine.getTitle() + ": " +
                magazine.calculateLateFee(3));


        // Loans
        System.out.println("\n--- Loans ---");

        library.lend(book, student);

        library.lend(book, staff);

        library.lend(dvd, staff);

        library.lend(magazine, staff);


        // Reservations
        System.out.println("\n--- Reservations ---");

        library.reserveIfPossible(book, staff);

        library.reserveIfPossible(dvd, staff);


        // Activity ranking
        System.out.println();

        library.printMembersByActivity();
    }
}