package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Student;
import lms.model.Staff;

import lms.service.Library;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;

public class Main {

    public static void attempt(
            Library library,
            String itemId,
            String memberId) {

        try {

            library.borrowItem(itemId, memberId);

        } catch (ItemNotAvailableException e) {

            System.out.println("Cannot borrow: " + e.getMessage());

        } catch (MemberNotFoundException e) {

            System.out.println("Unknown member: " + e.getMemberId());

        } finally {

            System.out.println(
                    "(attempt finished: item " +
                            itemId + ", member " + memberId + ")"
            );
        }
    }

    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book("B001", "Clean Code", "Robert C. Martin");
        Book book2 = new Book("B002", "Effective Java", "Joshua Bloch");
        Book book3 = new Book("B003", "Head First Java", "Kathy Sierra");
        Book book4 = new Book("B004", "Head First Java", "Kathy Sierra");

        DVD dvd1 = new DVD(
                "D001",
                "Introduction to Algorithms",
                120);

        library.addItem(book1);
        library.addItem(book2);
        library.addItem(book3);
        library.addItem(book4);
        library.addItem(dvd1);

        Student student1 = new Student(
                "M001",
                "Nadeesha Perera");

        Staff staff1 = new Staff(
                "M002",
                "Kasun Silva");

        library.addMember(student1);
        library.addMember(staff1);

        library.listItems();
        library.listMembers();


        System.out.println(" Successful borrow");

        attempt(library, "B001", "M001");

        System.out.println(" Already on loan (checked exception)");

        attempt(library, "B001", "M002");


        System.out.println(" Unknown member (unchecked exception) ");

        attempt(library, "D001", "M999");

        System.out.println(" Unknown item ");

        attempt(library, "X404", "M001");

        System.out.println(" Returning something not on loan");

        try {

            library.returnItem("D001");

        } catch (ItemNotAvailableException e) {

            System.out.println("Cannot return: " + e.getMessage());
        }

        System.out.println(" Bad data (IllegalArgumentException)");

        try {

            new Book("B002", " ", "Someone");

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid book: " + e.getMessage());
        }

        System.out.println("Student borrow limit ");

        attempt(library, "B002", "M001");
        attempt(library, "B003", "M001");
        attempt(library, "D001", "M001");



        attempt(library, "B004", "M001");

        System.out.println("Return frees a slot");

        try {

            library.returnItem("B001");

            System.out.println("Clean Code returned.");

        } catch (ItemNotAvailableException e) {

            System.out.println("Cannot return: " + e.getMessage());
        }

        attempt(library, "B004", "M001");
    }
}