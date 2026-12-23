package lms.model;

public class Magazine extends LibraryItem {

    private final String issue;

    public Magazine(String id, String title, String issue) {
        super(id, title);
        this.issue = issue;
    }

    @Override
    public String getType() {
        return "Magazine";
    }

    @Override
    public String getDetail() {
        return issue;
    }
}