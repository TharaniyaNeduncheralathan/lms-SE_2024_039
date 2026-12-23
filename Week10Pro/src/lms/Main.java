package lms;

import lms.model.*;
import lms.service.Library;
import lms.gui.LibraryFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        library.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));

        library.addItem(new Book("B002", "Effective Java", "Joshua Bloch"));


        library.addItem(new DVD("D001", "Java Tutorial", 120)
        );


        library.addItem(
                new Magazine("M001", "Tech Monthly", "Issue 10")
        );

        library.addMember(new Member("MB001", "Tharani"));

        library.addMember(new Member("MB002", "Nimalii"));

        library.borrow("B001", "MB001");
        library.borrow("D001", "MB001");

        library.borrow("B002", "MB002");

        SwingUtilities.invokeLater(() -> {

            LibraryFrame frame = new LibraryFrame(library);

            frame.setVisible(true);
        });
    }
}