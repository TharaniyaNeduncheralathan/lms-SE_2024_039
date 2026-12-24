package lms.model;

public class Item {
    private final String id, title, type, detail;

    public Item(String id, String title, String type, String detail) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.detail = detail;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getDetail() { return detail; }
}