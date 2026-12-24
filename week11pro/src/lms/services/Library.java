package lms.services;

import lms.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {

    private final List<LibraryItem> items = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public void addItem(LibraryItem item) {

        if (item == null) {
            throw new IllegalArgumentException(
                    "Item cannot be null"
            );
        }

        if (findItemById(item.getId()) != null) {
            throw new IllegalArgumentException(
                    "Item ID already exists: " + item.getId()
            );
        }

        items.add(item);
    }

    public void addMember(Member member) {

        if (member == null) {
            throw new IllegalArgumentException(
                    "Member cannot be null"
            );
        }

        if (findMemberById(member.getId()) != null) {
            throw new IllegalArgumentException(
                    "Member ID already exists: " + member.getId()
            );
        }

        members.add(member);
    }

    public LibraryItem findItemById(String id) {

        for (LibraryItem item : items) {

            if (item.getId().equals(id)) {
                return item;
            }
        }

        return null;
    }

    public Member findMemberById(String id) {

        for (Member member : members) {

            if (member.getId().equals(id)) {
                return member;
            }
        }

        return null;
    }

    public void borrowItem(String itemId, String memberId) {

        LibraryItem item = findItemById(itemId);
        Member member = findMemberById(memberId);

        if (item == null) {
            throw new IllegalArgumentException(
                    "Item not found: " + itemId
            );
        }

        if (member == null) {
            throw new IllegalArgumentException(
                    "Member not found: " + memberId
            );
        }

        if (item.isBorrowed()) {
            throw new IllegalStateException(
                    "Item is already borrowed"
            );
        }

        item.setBorrowed(true);
    }

    public void returnItem(String itemId) {

        LibraryItem item = findItemById(itemId);

        if (item == null) {
            throw new IllegalArgumentException(
                    "Item not found: " + itemId
            );
        }

        if (!item.isBorrowed()) {
            throw new IllegalStateException(
                    "Item is not borrowed"
            );
        }

        item.setBorrowed(false);
    }

    public List<LibraryItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }
}