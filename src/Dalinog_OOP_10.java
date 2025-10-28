import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Dalinog_OOP_10 {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", "10");
        s1.addCourse("Math");
        s1.addCourse("Physics");
        s1.addCourse("Biology");

        System.out.println(s1);

        s1.removeCourse("Physics");
        System.out.println("After removal: " + s1);

        // demonstrate getters
        System.out.println("Courses (unmodifiable): " + s1.getCourses());
    }
}

class Student {
    private String name;
    private String grade;
    private final List<String> courses;

    public Student(String name, String grade) {
        this.name = name == null ? "" : name;
        this.grade = grade == null ? "" : grade;
        this.courses = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getGrade() { return grade; }
    public List<String> getCourses() { return Collections.unmodifiableList(courses); }

    public void setName(String name) { this.name = name == null ? "" : name; }
    public void setGrade(String grade) { this.grade = grade == null ? "" : grade; }

    public boolean addCourse(String course) {
        if (course == null || course.isBlank()) return false;
        if (courses.contains(course)) return false; // avoid duplicates
        courses.add(course);
        return true;
    }

    public boolean removeCourse(String course) {
        if (course == null) return false;
        return courses.remove(course);
    }

    @Override
    public String toString() {
        return String.format("Student[name=%s, grade=%s, courses=%s]", name, grade, courses);
    }
}
