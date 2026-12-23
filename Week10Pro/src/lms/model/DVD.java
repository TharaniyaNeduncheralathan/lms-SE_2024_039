package lms.model;

public class DVD extends LibraryItem {

    private final int minutes;

    public DVD(String id, String title, int minutes) {
        super(id, title);
        this.minutes = minutes;
    }

    @Override
    public String getType() {
        return "DVD";
    }

    @Override
    public String getDetail() {
        return minutes + " min";
    }
}