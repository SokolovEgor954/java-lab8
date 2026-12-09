package lab08;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Institute {
    private final String name;
    private final Set<Faculty> faculties;

    public Institute(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва інституту не може бути порожньою!");
        }
        this.name = name;
        this.faculties = new HashSet<>();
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
        Set<Student> result = new HashSet<>();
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

    public Map<String, Double> getAverageGradeByFaculty() {
        Map<String, Double> averageGrades = new HashMap<>();
        for (Faculty faculty : faculties) {
            Set<Student> facultyStudents = faculty.getStudents();
            if (facultyStudents.isEmpty()) {
                averageGrades.put(faculty.getName(), 0.0);
                continue;
            }

            double sum = 0.0;
            for (Student student : facultyStudents) {
                sum += student.getAverageGrade();
            }
            double average = Math.round((sum / facultyStudents.size()) * 100.0) / 100.0;
            averageGrades.put(faculty.getName(), average);
        }
        return averageGrades;
    }
}
