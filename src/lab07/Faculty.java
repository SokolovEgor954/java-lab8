package lab07;

import java.util.Set;
import java.util.TreeSet;

public class Faculty {
    private final String name;
    private final Set<Student> students;

    public Faculty(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва факультету не може бути порожньою!");
        }
        this.name = name;
        this.students = new TreeSet<>();
    }

    public String getName() {
        return name;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new NullPointerException("Студент не може бути null!");
        }
        students.add(student);
    }

    @Override
    public String toString() {
        return "Факультет \"" + name + "\" (студентів: " + students.size() + ")";
    }
}
