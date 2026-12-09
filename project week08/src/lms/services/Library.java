package lms.services;

import lms.model.*;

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
}