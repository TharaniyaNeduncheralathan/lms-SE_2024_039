package lms.services;

import lms.model.*;
import lms.exception.*;

import java.util.List;

public class LibraryController {

    private Library library;

    public LibraryController(Library library) {

        this.library = library;
    }

    // Add item
    public void addItem(String type, String id,
                        String title, String detail) {

        if (library.hasItem(id)) {

            throw new IllegalArgumentException(
                    "Item ID already exists!"
            );
        }

        LibraryItem item;

        switch (type) {

            case "Book":

                item = new Book(id, title, detail);
                break;

            case "DVD":

                try {

                    int duration = Integer.parseInt(detail);

                    item = new DVD(id, title, duration);

                } catch (NumberFormatException e) {

                    throw new IllegalArgumentException(
                            "Duration must be a whole number"
                    );
                }

                break;

            case "Magazine":

                try {

                    int issue = Integer.parseInt(detail);

                    item = new Magazine(id, title, issue);

                } catch (NumberFormatException e) {

                    throw new IllegalArgumentException(
                            "Duration must be a whole number"
                    );
                }

                break;

            default:

                throw new IllegalArgumentException(
                        "Invalid item type!"
                );
        }

        library.addItem(item);
    }

    // Borrow item
    public void borrow(String itemId, String memberId)
            throws ItemNotAvailableException {

        library.borrowItem(itemId, memberId);
    }

    // Return item
    public void giveBack(String itemId)
            throws ItemNotAvailableException {

        library.returnItem(itemId);
    }

    // Get items
    public List<LibraryItem> getItems() {

        return library.getItems();
    }

    // Get members
    public List<Member> getMembers() {

        return library.getMembers();
    }
}