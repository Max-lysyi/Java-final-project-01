package entities;

import enums.Grade;
import interfaces.Payable;

public class Enrollment implements Payable {
    private int enrollmentId;
    private Student student;
    private Course course;
    private Grade grade;
    private boolean paid;

    public Enrollment(int enrollmentId, Student student, Course course) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.grade = Grade.NA; // Default grade
        this.paid = false;     // Default not paid
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    @Override
    public void pay() {
        this.paid = true;
    }

    @Override
    public boolean isPaid() {
        return paid;
    }
}
