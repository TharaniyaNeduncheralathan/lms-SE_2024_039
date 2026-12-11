package lms;

import lms.model.*;
import lms.services.Library;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        library.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));

        library.addItem(new Book("B002", "Refactoring", "Martin Fowler"));

        library.addItem(new DVD("D001", "Introduction to Algorithms", 120));

        library.addItem(new Magazine("G001", "Software Weekly", 42));


        library.addMember(new Student("M001", "Nadeesha Perera"));

        library.addMember(new Staff("M002", "Mr. Kasun Silva"));

        System.out.println("    LIBRARY MANAGEMENT SYSTEM");

        System.out.println("\nLibrary Items:");

        for (LibraryItem item : library.getItems()) {

            System.out.println(item.getId() + " | " + item.getTitle() + " | " + item.getClass().getSimpleName());
        }


        System.out.println("\nLibrary Members:");

        for (Member member : library.getMembers()) {

            System.out.println(
                    member.getMemberId() + " | " +
                            member.getName()
            );
        }


        System.out.println("\nTotal Items: " + library.getItems().size());

        System.out.println("Total Members: " + library.getMembers().size());

        System.out.println("\nProgram completed successfully!");
    }
}