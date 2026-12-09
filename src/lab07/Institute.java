package lab07;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Institute {
    private final String name;
    private final Set<Faculty> faculties;

    public Institute(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва інституту не може бути порожньою!");
        }
        this.name = name;
        Comparator<Faculty> facultyByNameComparator = Comparator.comparing(Faculty::getName);
        this.faculties = new TreeSet<>(facultyByNameComparator);
    }

    public String getName() {
        return name;
    }

    public Set<Faculty> getFaculties() {
        return faculties;
    }

    public void addFaculty(Faculty faculty) {
        if (faculty == null) {
            throw new NullPointerException("Факультет не може бути null!");
        }
        faculties.add(faculty);
    }

    public int getTotalStudentsCount() {
        int total = 0;
        Iterator<Faculty> iterator = faculties.iterator();
        while (iterator.hasNext()) {
            Faculty faculty = iterator.next();
            total += faculty.getStudents().size();
        }
        return total;
    }

    public Faculty getLargestFaculty() {
        if (faculties.isEmpty()) {
            throw new IllegalArgumentException("В інституті немає жодного факультету!");
        }

        Iterator iterator = faculties.iterator();
        Faculty largestFaculty = (Faculty) iterator.next();
        int maxStudents = largestFaculty.getStudents().size();

        while (iterator.hasNext()) {
            Faculty current = (Faculty) iterator.next();
            int currentCount = current.getStudents().size();
            if (currentCount > maxStudents) {
                maxStudents = currentCount;
                largestFaculty = current;
            }
        }
        return largestFaculty;
    }

    public Set<Student> getExcellentStudents() {
        Set<Student> result = new TreeSet<>();
        for (Faculty faculty : faculties) {
            for (Student student : faculty.getStudents()) {
                double grade = student.getAverageGrade();
                if (grade >= 95.0 && grade <= 100.0) {
                    result.add(student);
                }
            }
        }
        return result;
    }
}
