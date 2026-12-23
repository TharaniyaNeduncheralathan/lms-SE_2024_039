
package lms.service;

import lms.model.*;
import lms.repository.Repository;

import java.util.*;
import java.util.stream.Collectors;

public class Library {

    private final Repository<LibraryItem> items =
            new Repository<>(LibraryItem::getId);

    private final Repository<Member> members =
            new Repository<>(Member::getMemberId);
    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public List<LibraryItem> allItems() {
        return items.findAll();
    }

    public List<Member> allMembers() {
        return members.findAll();
    }

    public Member findMember(String memberId) {

        return members.findById(memberId)
                .orElseThrow(() ->
                        new MemberNotFoundException(memberId));
    }


    public LibraryItem findItem(String itemId) {

        return items.findById(itemId)
                .orElseThrow(() ->
                        new ItemNotFoundException(itemId));
    }


    public void borrow(String itemId, String memberId) {

        LibraryItem item = findItem(itemId);

        Member member = findMember(memberId);

        if (item.isBorrowed()) {
            throw new IllegalStateException(
                    item.getTitle() + " is already on loan"
            );
        }

        item.borrow(member);
    }


    public void giveBack(String itemId) {

        LibraryItem item = findItem(itemId);

        if (!item.isBorrowed()) {
            throw new IllegalStateException(
                    item.getTitle() + " is not on loan"
            );
        }

        item.giveBack();
    }


    public List<LibraryItem> search(String text) {

        String q = text.trim().toLowerCase();

        return items.search(i ->
                i.getTitle().toLowerCase().contains(q)
                        || i.getId().toLowerCase().contains(q)
                        || (i instanceof Book b &&
                        b.getAuthor().toLowerCase().contains(q))
        );
    }

    // Loans per member
    public Map<String, Long> loansPerMember() {

        return items.findAll().stream()
                .filter(LibraryItem::isBorrowed)
                .collect(Collectors.groupingBy(
                        i -> i.getBorrower().getName(),
                        TreeMap::new,
                        Collectors.counting()
                ));
    }

    // Available items
    public List<LibraryItem> availableItems() {

        return items.findAll().stream()
                .filter(i -> !i.isBorrowed())
                .sorted(Comparator.comparing(
                        LibraryItem::getTitle
                ))
                .toList();
    }

    // Extra stream query
    public List<String> borrowedTitlesSorted() {

        return items.findAll().stream()
                .filter(LibraryItem::isBorrowed)
                .map(LibraryItem::getTitle)
                .sorted()
                .toList();
    }
}