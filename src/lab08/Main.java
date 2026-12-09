package lab08;

import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Institute kpi = new Institute("КПІ ім. Ігоря Сікорського");

        Faculty fiot = new Faculty("ФІОТ");
        fiot.addStudent(new Student("Єгор", "Соколов", "ІА-6101", 95.5));
        fiot.addStudent(new Student("Олена", "Коваленко", "ІА-6204", 88.0));
        fiot.addStudent(new Student("Максим", "Бондаренко", "ІА-6321", 99.0));
        fiot.addStudent(new Student("Єгор", "Соколов", "ІА-6101", 95.5));

        Faculty ipsa = new Faculty("ІПСА");
        ipsa.addStudent(new Student("Анна", "Мельник", "ОМ-6201", 95.0));
        ipsa.addStudent(new Student("Дмитро", "Шевченко", "ОМ-6202", 79.5));

        Faculty fpm = new Faculty("ФПМ");
        fpm.addStudent(new Student("Софія", "Ткаченко", "ВН-6301", 91.2));

        kpi.addFaculty(fiot);
        kpi.addFaculty(ipsa);
        kpi.addFaculty(fpm);
        kpi.addFaculty(new Faculty("ФІОТ"));

        System.out.println("Інститут " + kpi.getName());
        System.out.println("1. Загальна кількість студентів: " + kpi.getTotalStudentsCount());
        System.out.println("2. Найбільший факультет: " + kpi.getLargestFaculty());

        System.out.println("3. Студенти з середнім балом 95...100:");
        Set<Student> topStudents = kpi.getExcellentStudents();
        for (Student s : topStudents) {
            System.out.println(" - " + s);
        }

        System.out.println("4. Середній бал по факультетах (HashMap):");
        Map<String, Double> averageByFaculty = kpi.getAverageGradeByFaculty();
        for (Map.Entry<String, Double> entry : averageByFaculty.entrySet()) {
            System.out.println(" - " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nПеревірка виняткових випадків:");
        try {
            new Student("Іван", "Кузьменко", "ІА-6400", 105.3);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        try {
            fiot.addStudent(null);
        } catch (NullPointerException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        try {
            Institute emptyInstitute = new Institute("Порожній інститут");
            emptyInstitute.getLargestFaculty();
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
