package lms.model;

public class DVD extends LibraryItem {

    private final int minutes;

    public DVD(String id, String title, int minutes) {
        super(id, title);
        this.minutes = minutes;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public String getDetails() {
        return minutes + " min";
    }
}