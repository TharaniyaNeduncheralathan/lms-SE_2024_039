package lms.service;

import lms.interfaces.Loanable;
import lms.interfaces.Reservable;
import lms.model.LibraryItem;
import lms.model.Member;

import java.util.ArrayList;
import java.util.Collections;

public class Library {

    private ArrayList<LibraryItem> items;
    private ArrayList<Member> members;

    public Library() {
        items = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add LibraryItem
    public void addItem(LibraryItem item) {
        items.add(item);
    }

    // Add Member
    public void addMember(Member member) {
        members.add(member);
    }

    // Find item by ID
    public LibraryItem findItem(String id) {

        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }

        return null;
    }

    // Find member by ID
    public Member findMember(String memberId) {

        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }

        return null;
    }

    // Lend any Loanable object
    public void lend(Loanable thing, Member member) {
        thing.loan(member);
    }

    // Reserve item if it supports Reservable
    public void reserveIfPossible(LibraryItem item, Member member) {

        if (item instanceof Reservable r) {
            r.reserve(member);
        }
        else {
            System.out.println(item.getTitle() + " cannot be reserved.");
        }
    }

    // Print members sorted by borrowing activity
    public void printMembersByActivity() {

        ArrayList<Member> sortedMembers = new ArrayList<>(members);

        Collections.sort(sortedMembers);

        System.out.println("--- Members ranked by activity ---");

        for (Member member : sortedMembers) {
            System.out.println(
                    member.getName() + " (" +
                            member.getBorrowedCount() + " borrowed)"
            );
        }
    }
}