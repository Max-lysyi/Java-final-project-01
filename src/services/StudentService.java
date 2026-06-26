package services;

import entities.Student;
import enums.StudentStatus;

public class StudentService {
    private Student[] students = new Student[100];
    private int studentCount = 0;
    private int nextId = 1;

    public void addStudent(String name, String email, int year, StudentStatus status) {
        if (year < 1) {
            throw new IllegalArgumentException("Рік навчання має бути більше 0.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Неправильний формат email.");
        }
        if (studentCount >= students.length) {
            System.out.println("Масив студентів переповнений.");
            return;
        }

        students[studentCount] = new Student(nextId++, name, email, year, status);
        studentCount++;
        System.out.println("Студента успішно додано.");
    }

    public void printAllStudents() {
        if (studentCount == 0) {
            System.out.println("Список студентів порожній.");
            return;
        }
        System.out.println(" ID | ПІБ             | Email                | Рік | Статус");
        System.out.println("----------------------------------------------------------------");
        for (int i = 0; i < studentCount; i++) {
            printStudent(students[i]);
        }
    }

    public Student getStudentById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    public void updateStudentData(int id, String name, String email, int year) {
        Student student = getStudentById(id);
        if (student == null) {
            System.out.println("Студента з таким ID не знайдено.");
            return;
        }
        if (year < 1) {
            throw new IllegalArgumentException("Рік навчання має бути більше 0.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Неправильний формат email.");
        }

        student.setName(name);
        student.setEmail(email);
        student.setYear(year);
        System.out.println("Дані студента оновлено.");
    }

    public void changeStudentStatus(int id, StudentStatus newStatus) {
        Student student = getStudentById(id);
        if (student == null) {
            System.out.println("Студента з таким ID не знайдено.");
            return;
        }
        student.setStatus(newStatus);
        System.out.println("Статус студента змінено на " + newStatus);
    }

    public void deleteStudent(int id) {
        int indexToRemove = -1;
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            System.out.println("Студента з таким ID не знайдено.");
            return;
        }

        // Shift elements to the left
        for (int i = indexToRemove; i < studentCount - 1; i++) {
            students[i] = students[i + 1];
        }
        students[studentCount - 1] = null;
        studentCount--;
        System.out.println("Студента видалено.");
    }

    // Filter by status
    public void printStudentsByStatus(StudentStatus status) {
        boolean found = false;
        System.out.println("Студенти зі статусом " + status + ":");
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStatus() == status) {
                printStudent(students[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Студентів не знайдено.");
        }
    }

    // Filter by year
    public void printStudentsByYear(int year) {
        boolean found = false;
        System.out.println("Студенти " + year + " року навчання:");
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getYear() == year) {
                printStudent(students[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Студентів не знайдено.");
        }
    }

    // Sort by name (Bubble Sort)
    public void printStudentsSortedByName() {
        if (studentCount == 0) {
            System.out.println("Список студентів порожній.");
            return;
        }

        // Create a copy to not alter original array order (or we can sort in place)
        Student[] copy = new Student[studentCount];
        for (int i = 0; i < studentCount; i++) {
            copy[i] = students[i];
        }

        // Bubble sort
        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - i - 1; j++) {
                if (copy[j].getName().compareToIgnoreCase(copy[j + 1].getName()) > 0) {
                    Student temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                }
            }
        }

        System.out.println("Студенти (відсортовані за ПІБ):");
        for (int i = 0; i < studentCount; i++) {
            printStudent(copy[i]);
        }
    }

    // Search by name or email part
    public void searchStudents(String query) {
        boolean found = false;
        String lowerQuery = query.toLowerCase();
        System.out.println("Результати пошуку для '" + query + "':");
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getName().toLowerCase().contains(lowerQuery) ||
                students[i].getEmail().toLowerCase().contains(lowerQuery)) {
                printStudent(students[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Нічого не знайдено.");
        }
    }

    private void printStudent(Student s) {
        System.out.printf(" %2d | %-15s | %-20s | %-3d | %s\n",
                s.getId(),
                s.getName(),
                s.getEmail(),
                s.getYear(),
                s.getStatus());
    }

    public Student[] getAllStudents() {
        Student[] result = new Student[studentCount];
        for(int i = 0; i < studentCount; i++){
            result[i] = students[i];
        }
        return result;
    }
}