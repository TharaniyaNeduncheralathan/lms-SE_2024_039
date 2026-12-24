package lms.model;

public class Magazine extends LibraryItem {

    private final String issue;

    public Magazine(String id, String title, String issue) {
        super(id, title);
        this.issue = issue;
    }

    public String getIssue() {
        return issue;
    }

    @Override
    public String getDetails() {
        return issue;
    }
}