package lms.model;

public class Staff extends Member {

    public Staff(String id, String name) {
        super(id, name);
    }

    @Override
    public String getType() {
        return "STAFF";
    }
}