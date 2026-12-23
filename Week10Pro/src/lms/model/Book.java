package lms.model;

public class Book extends LibraryItem {

    private final String author;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getType() {
        return "Book";
    }

    @Override
    public String getDetail() {
        return author;
    }
}