package lms;

import javax.swing.SwingUtilities;

import lms.model.*;
import lms.services.Library;
import lms.services.LibraryController;
import lms.ui.MainFrame;

public class GuiMain {

    public static void main(String[] args) {

        Library library = new Library();

        library.addItem(
                new Book("B001", "Clean Code", "Robert C. Martin")
        );

        library.addItem(
                new Book("B002", "Refactoring", "Martin Fowler")
        );

        library.addItem(
                new DVD("D001", "Introduction to Algorithms", 120)
        );

        library.addItem(new Magazine("G001", "Software Weekly", 42)
        );

        library.addMember(new Student("M001", "Nadeesha Perera")
        );

        library.addMember(new Staff("M002", "Mr. Kasun Silva")
        );

        LibraryController controller =
                new LibraryController(library);

        SwingUtilities.invokeLater(() -> {

            MainFrame frame = new MainFrame(controller);

            frame.setVisible(true);

        });
    }
}