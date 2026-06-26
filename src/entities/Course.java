package entities;

public class Course {
    private int courseId;
    private String name;
    private int credits;
    private Teacher teacher;

    public Course(int courseId, String name, int credits, Teacher teacher) {
        this.courseId = courseId;
        this.name = name;
        this.credits = credits;
        this.teacher = teacher;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }
}
