package lms;

import lms.controller.LibraryController;
import lms.dao.Database;
import lms.dao.ItemDAO;
import lms.dao.MemberDAO;
import lms.dao.LoanDAO;
import lms.gui.MainFrame;
import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Staff;
import lms.model.Student;
import lms.services.Library;

import javax.swing.SwingUtilities;

public class GuiMain {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Create database tables
            Database.init();

            // Create DAO objects
            ItemDAO itemDAO = new ItemDAO();
            MemberDAO memberDAO = new MemberDAO();
            LoanDAO loanDAO = new LoanDAO();

            // Seed demo data only when tables are empty
            if (itemDAO.findAll().isEmpty()) {

                itemDAO.insert(new Book(
                        "B001",
                        "Clean Code",
                        "Robert C. Martin"
                ));

                itemDAO.insert(new Book(
                        "B002",
                        "Refactoring",
                        "Martin Fowler"
                ));

                itemDAO.insert(new DVD(
                        "D001",
                        "Introduction to Algorithms",
                        120
                ));

                itemDAO.insert(new Magazine(
                        "G001",
                        "Software Weekly",
                        "Issue 42"
                ));
            }

            if (memberDAO.findAll().isEmpty()) {

                memberDAO.insert(new Student(
                        "M001",
                        "Nadeesha Perera"
                ));

                memberDAO.insert(new Staff(
                        "M002",
                        "Mr. Kasun Silva"
                ));
            }

            // Create library
            Library library = new Library();

            // Create controller
            LibraryController controller =
                    new LibraryController(
                            library,
                            itemDAO,
                            memberDAO,
                            loanDAO
                    );

            // Restore database records
            controller.loadFromDatabase();

            // Show GUI
            MainFrame frame = new MainFrame(controller);
            frame.setVisible(true);
        });
    }
}