package lms.model;

public abstract class LibraryItem {

    private final String id;
    private final String title;
    private boolean borrowed;

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
        this.borrowed = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public abstract String getDetails();

    @Override
    public String toString() {
        return id + " - " + title;
    }
}