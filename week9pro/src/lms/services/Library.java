package lms.services;

import lms.model.*;
import lms.exception.ItemNotAvailableException;
import     lms.exception.MemberNotFoundException;


import java.util.ArrayList;
import java.util.List;

public class Library {

    private final List<LibraryItem> items;
    private final List<Member> members;

    public Library() {

        items = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addItem(LibraryItem item) {

        items.add(item);
    }

    public void addMember(Member member) {

        members.add(member);
    }

    public List<LibraryItem> getItems() {
        return items;
    }

    public List<Member> getMembers() {
        return members;
    }

    // Check duplicate item ID
    public boolean hasItem(String id) {

        for (LibraryItem item : items) {

            if (item.getId().equals(id)) {
                return true;
            }
        }

        return false;
    }

    // Find item
    public LibraryItem findItem(String id)
            throws ItemNotAvailableException {

        for (LibraryItem item : items) {

            if (item.getId().equals(id)) {
                return item;
            }
        }

        throw new ItemNotAvailableException(
                "Item not found: " + id
        );
    }

    // Find member
    public Member findMember(String id) {

        for (Member member : members) {

            if (member.getMemberId().equals(id)) {
                return member;
            }
        }

        throw new MemberNotFoundException(
                "Member not found: " + id
        );
    }

    // Borrow
    public void borrowItem(String itemId, String memberId)
            throws ItemNotAvailableException {

        LibraryItem item = findItem(itemId);

        Member member = findMember(memberId);

        if (item instanceof Loanable) {

            ((Loanable) item).loan(member);
        }
    }

    // Return
    public void returnItem(String itemId)
            throws ItemNotAvailableException {

        LibraryItem item = findItem(itemId);

        item.returnItem();
    }
}