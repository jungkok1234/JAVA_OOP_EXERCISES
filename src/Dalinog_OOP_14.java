import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Dalinog_OOP_14 {
    public static void main(String[] args) {
        School school = new School("Central High");

        Student s1 = new Student("S001", "Alice");
        Student s2 = new Student("S002", "Bob");

        Teacher t1 = new Teacher("T001", "Mr. Smith");
        Teacher t2 = new Teacher("T002", "Ms. Lee");

        school.addStudent(s1);
        school.addStudent(s2);

        school.addTeacher(t1);
        school.addTeacher(t2);

        school.createClass("C101", "Math 101");
        school.assignTeacherToClass("C101", "T001");
        school.assignStudentToClass("C101", "S001");
        school.assignStudentToClass("C101", "S002");

        System.out.println("Students:");
        school.listStudents();

        System.out.println("\nTeachers:");
        school.listTeachers();

        System.out.println("\nClasses:");
        school.listClasses();

        System.out.println("\nRemoving student S002...");
        school.removeStudentById("S002");
        school.listStudents();
    }
}

class School {
    private final String name;
    private final List<Student> students = new ArrayList<>();
    private final List<Teacher> teachers = new ArrayList<>();
    private final List<SchoolClass> classes = new ArrayList<>();

    public School(String name) {
        this.name = name == null ? "" : name;
    }

    // Students
    public boolean addStudent(Student s) {
        if (s == null || findStudentById(s.getId()) != null) return false;
        students.add(s);
        return true;
    }

    public boolean removeStudentById(String id) {
        if (id == null) return false;
        // remove from any class first
        for (SchoolClass sc : classes) sc.removeStudentById(id);
        return students.removeIf(s -> id.equals(s.getId()));
    }

    public Student findStudentById(String id) {
        if (id == null) return null;
        for (Student s : students) if (id.equals(s.getId())) return s;
        return null;
    }

    public List<Student> listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students.");
            return Collections.emptyList();
        }
        for (Student s : students) System.out.println(s);
        return Collections.unmodifiableList(students);
    }

    // Teachers
    public boolean addTeacher(Teacher t) {
        if (t == null || findTeacherById(t.getId()) != null) return false;
        teachers.add(t);
        return true;
    }

    public boolean removeTeacherById(String id) {
        if (id == null) return false;
        // unassign from classes
        for (SchoolClass sc : classes) sc.unassignTeacherById(id);
        return teachers.removeIf(t -> id.equals(t.getId()));
    }

    public Teacher findTeacherById(String id) {
        if (id == null) return null;
        for (Teacher t : teachers) if (id.equals(t.getId())) return t;
        return null;
    }

    public List<Teacher> listTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No teachers.");
            return Collections.emptyList();
        }
        for (Teacher t : teachers) System.out.println(t);
        return Collections.unmodifiableList(teachers);
    }

    // Classes
    public boolean createClass(String classId, String className) {
        if (classId == null || findClassById(classId) != null) return false;
        classes.add(new SchoolClass(classId, className));
        return true;
    }

    public boolean removeClassById(String classId) {
        if (classId == null) return false;
        return classes.removeIf(c -> classId.equals(c.getId()));
    }

    public SchoolClass findClassById(String classId) {
        if (classId == null) return null;
        for (SchoolClass c : classes) if (classId.equals(c.getId())) return c;
        return null;
    }

    public boolean assignStudentToClass(String classId, String studentId) {
        SchoolClass sc = findClassById(classId);
        Student s = findStudentById(studentId);
        if (sc == null || s == null) return false;
        return sc.addStudent(s);
    }

    public boolean assignTeacherToClass(String classId, String teacherId) {
        SchoolClass sc = findClassById(classId);
        Teacher t = findTeacherById(teacherId);
        if (sc == null || t == null) return false;
        sc.setTeacher(t);
        return true;
    }

    public void listClasses() {
        if (classes.isEmpty()) {
            System.out.println("No classes.");
            return;
        }
        for (SchoolClass c : classes) System.out.println(c);
    }
}

class Student {
    private final String id;
    private String name;

    public Student(String id, String name) {
        this.id = id == null ? "" : id;
        this.name = name == null ? "" : name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name == null ? "" : name; }

    @Override
    public String toString() { return String.format("Student[%s] %s", id, name); }
}

class Teacher {
    private final String id;
    private String name;

    public Teacher(String id, String name) {
        this.id = id == null ? "" : id;
        this.name = name == null ? "" : name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name == null ? "" : name; }

    @Override
    public String toString() { return String.format("Teacher[%s] %s", id, name); }
}

class SchoolClass {
    private final String id;
    private String name;
    private Teacher teacher;
    private final List<Student> enrolled = new ArrayList<>();

    public SchoolClass(String id, String name) {
        this.id = id == null ? "" : id;
        this.name = name == null ? "" : name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Teacher getTeacher() { return teacher; }

    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public boolean addStudent(Student s) {
        if (s == null) return false;
        for (Student e : enrolled) if (Objects.equals(e.getId(), s.getId())) return false;
        enrolled.add(s);
        return true;
    }

    public boolean removeStudentById(String studentId) {
        if (studentId == null) return false;
        return enrolled.removeIf(s -> studentId.equals(s.getId()));
    }

    public void unassignTeacherById(String teacherId) {
        if (teacher != null && Objects.equals(teacher.getId(), teacherId)) teacher = null;
    }

    @Override
    public String toString() {
        String t = teacher == null ? "None" : teacher.getName() + " (" + teacher.getId() + ")";
        return String.format("Class[%s] %s | Teacher: %s | Enrolled: %s",
                id, name, t, enrolled);
    }
}
