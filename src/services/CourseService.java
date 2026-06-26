package services;

import entities.Course;
import entities.Teacher;

public class CourseService {
    private Course[] courses = new Course[100];
    private int courseCount = 0;
    private int nextId = 1;

    public void addCourse(String name, int credits, Teacher teacher) {
        if (credits < 1) {
            throw new IllegalArgumentException("Кількість кредитів має бути більше 0.");
        }
        if (teacher == null) {
            throw new IllegalArgumentException("Курс повинен мати викладача.");
        }
        if (courseCount >= courses.length) {
            System.out.println("Масив курсів переповнений.");
            return;
        }

        courses[courseCount] = new Course(nextId++, name, credits, teacher);
        courseCount++;
        System.out.println("Курс успішно додано.");
    }

    public void printAllCourses() {
        if (courseCount == 0) {
            System.out.println("Список курсів порожній.");
            return;
        }
        System.out.println(" ID | Назва           | Кредити | Викладач (ID: Ім'я)");
        System.out.println("---------------------------------------------------------");
        for (int i = 0; i < courseCount; i++) {
            printCourse(courses[i]);
        }
    }

    public Course getCourseById(int id) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId() == id) {
                return courses[i];
            }
        }
        return null;
    }

    public void updateCourseData(int id, String name, int credits, Teacher teacher) {
        Course course = getCourseById(id);
        if (course == null) {
            System.out.println("Курс з таким ID не знайдено.");
            return;
        }
        if (credits < 1) {
            throw new IllegalArgumentException("Кількість кредитів має бути більше 0.");
        }
        if (teacher == null) {
            throw new IllegalArgumentException("Курс повинен мати викладача.");
        }

        course.setName(name);
        course.setCredits(credits);
        course.setTeacher(teacher);
        System.out.println("Дані курсу оновлено.");
    }

    public void deleteCourse(int id) {
        int indexToRemove = -1;
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId() == id) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            System.out.println("Курс з таким ID не знайдено.");
            return;
        }

        for (int i = indexToRemove; i < courseCount - 1; i++) {
            courses[i] = courses[i + 1];
        }
        courses[courseCount - 1] = null;
        courseCount--;
        System.out.println("Курс видалено.");
    }

    public void filterCoursesByTeacher(int teacherId) {
        boolean found = false;
        System.out.println("Курси викладача з ID " + teacherId + ":");
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getTeacher().getId() == teacherId) {
                printCourse(courses[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Курсів не знайдено.");
        }
    }

    public void filterCoursesByCredits(int credits) {
        boolean found = false;
        System.out.println("Курси з кількістю кредитів " + credits + ":");
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCredits() == credits) {
                printCourse(courses[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Курсів не знайдено.");
        }
    }

    private void printCourse(Course c) {
        System.out.printf(" %2d | %-15s | %-7d | (ID:%d) %s\n",
                c.getCourseId(),
                c.getName(),
                c.getCredits(),
                c.getTeacher().getId(),
                c.getTeacher().getName());
    }
}
