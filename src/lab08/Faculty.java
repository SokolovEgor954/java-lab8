package lab08;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Faculty {
    private final String name;
    private final Set<Student> students;

    public Faculty(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва факультету не може бути порожньою!");
        }
        this.name = name;
        this.students = new HashSet<>();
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Faculty faculty)) return false;
        return Objects.equals(name, faculty.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Факультет \"" + name + "\" (студентів: " + students.size() + ")";
    }
}
