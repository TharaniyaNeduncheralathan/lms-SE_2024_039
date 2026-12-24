package lms.model;

public class Student extends Member {

    public Student(String id, String name) {
        super(id, name);
    }

    @Override
    public String getType() {
        return "STUDENT";
    }
}