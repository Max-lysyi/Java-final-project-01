package services;

import entities.Teacher;
import enums.TeacherPosition;

public class TeacherService {
    private Teacher[] teachers = new Teacher[100];
    private int teacherCount = 0;
    private int nextId = 1;

    public void addTeacher(String name, String email, TeacherPosition position) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Неправильний формат email.");
        }
        if (teacherCount >= teachers.length) {
            System.out.println("Масив викладачів переповнений.");
            return;
        }

        teachers[teacherCount] = new Teacher(nextId++, name, email, position);
        teacherCount++;
        System.out.println("Викладача успішно додано.");
    }

    public void printAllTeachers() {
        if (teacherCount == 0) {
            System.out.println("Список викладачів порожній.");
            return;
        }
        System.out.println(" ID | ПІБ             | Email                | Посада");
        System.out.println("---------------------------------------------------------");
        for (int i = 0; i < teacherCount; i++) {
            printTeacher(teachers[i]);
        }
    }

    public Teacher getTeacherById(int id) {
        for (int i = 0; i < teacherCount; i++) {
            if (teachers[i].getId() == id) {
                return teachers[i];
            }
        }
        return null;
    }

    public void updateTeacherData(int id, String name, String email, TeacherPosition position) {
        Teacher teacher = getTeacherById(id);
        if (teacher == null) {
            System.out.println("Викладача з таким ID не знайдено.");
            return;
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Неправильний формат email.");
        }

        teacher.setName(name);
        teacher.setEmail(email);
        teacher.setPosition(position);
        System.out.println("Дані викладача оновлено.");
    }

    public void deleteTeacher(int id) {
        int indexToRemove = -1;
        for (int i = 0; i < teacherCount; i++) {
            if (teachers[i].getId() == id) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            System.out.println("Викладача з таким ID не знайдено.");
            return;
        }

        for (int i = indexToRemove; i < teacherCount - 1; i++) {
            teachers[i] = teachers[i + 1];
        }
        teachers[teacherCount - 1] = null;
        teacherCount--;
        System.out.println("Викладача видалено.");
    }

    private void printTeacher(Teacher t) {
        System.out.printf(" %2d | %-15s | %-20s | %s\n",
                t.getId(),
                t.getName(),
                t.getEmail(),
                t.getPosition());
    }
}
