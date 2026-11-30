package lms.service;

import lms.model.LibraryItem;
import lms.model.Member;
import lms.model.Loanable;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;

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

    public Member findMember(String memberId) {

        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }

        throw new MemberNotFoundException(memberId);
    }

    public LibraryItem findItem(String itemId)
            throws ItemNotAvailableException {

        for (LibraryItem item : items) {
            if (item.getId().equals(itemId)) {
                return item;
            }
        }

        throw new ItemNotAvailableException(
                "No item with id '" + itemId + "'"
        );
    }

    public void lend(Loanable loanable, Member member)
            throws ItemNotAvailableException {

        loanable.loan(member);
    }

    public void borrowItem(String itemId, String memberId)
            throws ItemNotAvailableException {

        Member member = findMember(memberId);

        LibraryItem item = findItem(itemId);

        lend(item, member);
    }

    public void returnItem(String itemId)
            throws ItemNotAvailableException {

        LibraryItem item = findItem(itemId);

        item.returnItem();
    }

    public void listItems() {

        System.out.println("Items in the library ");

        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }

    public void listMembers() {

        System.out.println(" Registered members ");

        for (Member member : members) {
            System.out.println(member);
        }
    }
}