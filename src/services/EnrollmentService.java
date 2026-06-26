package services;

import entities.Course;
import entities.Enrollment;
import entities.Student;
import enums.Grade;
import util.GPAUtils;

public class EnrollmentService {
    private Enrollment[] enrollments = new Enrollment[200]; // Maybe more enrollments
    private int enrollmentCount = 0;
    private int nextId = 1;

    public void enrollStudent(Student student, Course course) {
        if (student == null || course == null) {
            throw new IllegalArgumentException("Студент або курс не можуть бути null.");
        }
        if (enrollmentCount >= enrollments.length) {
            System.out.println("Масив зарахувань переповнений.");
            return;
        }

        // Check if already enrolled
        for (int i = 0; i < enrollmentCount; i++) {
            if (enrollments[i].getStudent().getId() == student.getId() &&
                enrollments[i].getCourse().getCourseId() == course.getCourseId()) {
                System.out.println("Студент вже зарахований на цей курс.");
                return;
            }
        }

        enrollments[enrollmentCount] = new Enrollment(nextId++, student, course);
        enrollmentCount++;
        System.out.println("Студента успішно зараховано на курс.");
    }

    public void setGrade(int enrollmentId, Grade grade) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        if (enrollment == null) {
            System.out.println("Зарахування з таким ID не знайдено.");
            return;
        }
        enrollment.setGrade(grade);
        System.out.println("Оцінку виставлено: " + grade);
    }

    public void payForCourse(int enrollmentId) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        if (enrollment == null) {
            System.out.println("Зарахування з таким ID не знайдено.");
            return;
        }
        enrollment.pay();
        System.out.println("Курс успішно оплачено.");
    }

    public Enrollment getEnrollmentById(int id) {
        for (int i = 0; i < enrollmentCount; i++) {
            if (enrollments[i].getEnrollmentId() == id) {
                return enrollments[i];
            }
        }
        return null;
    }

    public void printAllEnrollments() {
        if (enrollmentCount == 0) {
            System.out.println("Список зарахувань порожній.");
            return;
        }
        System.out.println(" ID | Студент         | Курс            | Оцінка | Оплачено");
        System.out.println("-------------------------------------------------------------");
        for (int i = 0; i < enrollmentCount; i++) {
            printEnrollment(enrollments[i]);
        }
    }

    public void printStudentTranscript(int studentId) {
        System.out.println("--- Транскрипт студента з ID " + studentId + " ---");
        boolean found = false;
        Enrollment[] studentEnrollments = new Enrollment[100];
        int count = 0;

        for (int i = 0; i < enrollmentCount; i++) {
            if (enrollments[i].getStudent().getId() == studentId) {
                printEnrollment(enrollments[i]);
                studentEnrollments[count++] = enrollments[i];
                found = true;
            }
        }

        if (!found) {
            System.out.println("Студент не має зарахувань.");
            return;
        }

        double gpa = GPAUtils.calculateGPA(studentEnrollments, count);
        System.out.printf("Середній бал (GPA): %.2f\n", gpa);
    }

    public void printUnpaidEnrollments() {
        boolean found = false;
        System.out.println("Список неоплачених курсів:");
        for (int i = 0; i < enrollmentCount; i++) {
            if (!enrollments[i].isPaid()) {
                printEnrollment(enrollments[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Усі курси оплачено.");
        }
    }

    private void printEnrollment(Enrollment e) {
        System.out.printf(" %2d | %-15s | %-15s | %-6s | %s\n",
                e.getEnrollmentId(),
                e.getStudent().getName(),
                e.getCourse().getName(),
                e.getGrade(),
                e.isPaid() ? "Так" : "Ні");
    }

    public Enrollment[] getAllEnrollments() {
        Enrollment[] result = new Enrollment[enrollmentCount];
        for(int i = 0; i < enrollmentCount; i++){
            result[i] = enrollments[i];
        }
        return result;
    }

    public int getEnrollmentCount() {
        return enrollmentCount;
    }
}
