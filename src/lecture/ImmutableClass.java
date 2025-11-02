package lecture;

import java.util.List;

public final class ImmutableClass {

    private final String name;
    private final List<String> grades;

    public ImmutableClass(String name, List<String> grades) {
        this.name = name;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public List<String> getGrades() {
        return List.copyOf(grades);
    }
}
