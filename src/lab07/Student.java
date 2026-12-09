package lab07;

import java.util.Objects;

public class Student implements Comparable<Student> {
    private final String firstName;
    private final String lastName;
    private final String recordBookNumber;
    private double averageGrade;

    public Student(String firstName, String lastName, String recordBookNumber, double averageGrade) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("Ім'я студента не може бути порожнім!");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Прізвище студента не може бути порожнім!");
        }
        if (recordBookNumber == null || recordBookNumber.isBlank()) {
            throw new IllegalArgumentException("Номер залікової книжки студента не може бути порожнім!");
        }
        setAverageGrade(averageGrade);

        this.firstName = firstName;
        this.lastName = lastName;
        this.recordBookNumber = recordBookNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getRecordBookNumber() {
        return recordBookNumber;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    public void setAverageGrade(double averageGrade) {
        if (averageGrade < 0.0 || averageGrade > 100.0) {
            throw new IllegalArgumentException("Середній бал має бути в межах від 0 до 100!");
        }
        this.averageGrade = averageGrade;
    }

    @Override
    public int compareTo(Student other){
        if (other == null){
            throw new NullPointerException("Неможливо порівняти студента з null");
        }

        int lastNameCompare = this.lastName.compareTo(other.lastName);
        if (lastNameCompare != 0) {
            return lastNameCompare;
        }

        int firstNameCompare = this.firstName.compareTo(other.firstName);
        if (firstNameCompare != 0) {
            return firstNameCompare;
        }
        return this.recordBookNumber.compareTo(other.recordBookNumber);

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student student)) return false;
        return Objects.equals(firstName, student.firstName)
                && Objects.equals(lastName, student.lastName)
                && Objects.equals(recordBookNumber, student.recordBookNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, recordBookNumber);
    }

    @Override
    public String toString() {
        return lastName + " " + firstName + " (заліковка: " + recordBookNumber + ", середній бал: " + averageGrade + ")";
    }
}
