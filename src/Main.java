import java.util.InputMismatchException;
import java.util.Scanner;

import entities.Course;
import entities.Enrollment;
import entities.Student;
import entities.Teacher;
import enums.Grade;
import enums.StudentStatus;
import enums.TeacherPosition;
import services.CourseService;
import services.EnrollmentService;
import services.StudentService;
import services.TeacherService;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final TeacherService teacherService = new TeacherService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {

        seedData();

        boolean isRunning = true;
        while (isRunning) {
            try {
                System.out.println("\n--- Головне меню ---");
                System.out.println("1. Студенти");
                System.out.println("2. Викладачі");
                System.out.println("3. Курси");
                System.out.println("4. Зарахування");
                System.out.println("5. Звіти/Пошук");
                System.out.println("0. Вихід");
                System.out.print("Оберіть пункт: ");

                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1 -> handleStudentsMenu();
                    case 2 -> handleTeachersMenu();
                    case 3 -> handleCoursesMenu();
                    case 4 -> handleEnrollmentsMenu();
                    case 5 -> handleReportsMenu();
                    case 0 -> {
                        System.out.println("Вихід з програми...");
                        isRunning = false;
                    }
                    default -> System.out.println("Неправильний вибір. Спробуйте ще раз.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Помилка: Введіть числове значення.");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка вводу: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Невідома помилка: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    private static void handleStudentsMenu() {
        System.out.println("\n--- Меню Студентів ---");
        System.out.println("1. Додати студента");
        System.out.println("2. Показати всіх студентів");
        System.out.println("3. Оновити дані студента");
        System.out.println("4. Видалити студента");
        System.out.println("5. Змінити статус студента");
        System.out.println("6. Фільтр: за статусом");
        System.out.println("7. Фільтр: за роком навчання");
        System.out.println("8. Сортування: за ПІБ");
        System.out.print("Оберіть дію: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Введіть ім'я: ");
                String name = scanner.nextLine();
                System.out.print("Введіть email: ");
                String email = scanner.nextLine();
                System.out.print("Введіть рік: ");
                int year = scanner.nextInt();
                System.out.print("Введіть статус (ACTIVE, ON_LEAVE, EXPELLED, GRADUATED): ");
                String statusStr = scanner.next().toUpperCase();
                studentService.addStudent(name, email, year, StudentStatus.valueOf(statusStr));
            }
            case 2 -> studentService.printAllStudents();
            case 3 -> {
                System.out.print("Введіть ID студента: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Нове ім'я: ");
                String name = scanner.nextLine();
                System.out.print("Новий email: ");
                String email = scanner.nextLine();
                System.out.print("Новий рік: ");
                int year = scanner.nextInt();
                studentService.updateStudentData(id, name, email, year);
            }
            case 4 -> {
                System.out.print("Введіть ID студента: ");
                studentService.deleteStudent(scanner.nextInt());
            }
            case 5 -> {
                System.out.print("Введіть ID студента: ");
                int id = scanner.nextInt();
                System.out.print("Новий статус (ACTIVE, ON_LEAVE, EXPELLED, GRADUATED): ");
                String statusStr = scanner.next().toUpperCase();
                studentService.changeStudentStatus(id, StudentStatus.valueOf(statusStr));
            }
            case 6 -> {
                System.out.print("Введіть статус: ");
                String statusStr = scanner.next().toUpperCase();
                studentService.printStudentsByStatus(StudentStatus.valueOf(statusStr));
            }
            case 7 -> {
                System.out.print("Введіть рік: ");
                studentService.printStudentsByYear(scanner.nextInt());
            }
            case 8 -> studentService.printStudentsSortedByName();
            default -> System.out.println("Неправильний вибір.");
        }
    }

    private static void handleTeachersMenu() {
        System.out.println("\n--- Меню Викладачів ---");
        System.out.println("1. Додати викладача");
        System.out.println("2. Показати всіх викладачів");
        System.out.println("3. Оновити дані викладача");
        System.out.println("4. Видалити викладача");
        System.out.print("Оберіть дію: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Введіть ім'я: ");
                String name = scanner.nextLine();
                System.out.print("Введіть email: ");
                String email = scanner.nextLine();
                System.out.print("Введіть посаду (ASSISTANT, LECTURER, PROFESSOR): ");
                String positionStr = scanner.next().toUpperCase();
                teacherService.addTeacher(name, email, TeacherPosition.valueOf(positionStr));
            }
            case 2 -> teacherService.printAllTeachers();
            case 3 -> {
                System.out.print("Введіть ID викладача: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Нове ім'я: ");
                String name = scanner.nextLine();
                System.out.print("Новий email: ");
                String email = scanner.nextLine();
                System.out.print("Нова посада: ");
                String positionStr = scanner.next().toUpperCase();
                teacherService.updateTeacherData(id, name, email, TeacherPosition.valueOf(positionStr));
            }
            case 4 -> {
                System.out.print("Введіть ID викладача: ");
                teacherService.deleteTeacher(scanner.nextInt());
            }
            default -> System.out.println("Неправильний вибір.");
        }
    }

    private static void handleCoursesMenu() {
        System.out.println("\n--- Меню Курсів ---");
        System.out.println("1. Додати курс");
        System.out.println("2. Показати всі курси");
        System.out.println("3. Оновити дані курсу");
        System.out.println("4. Видалити курс");
        System.out.println("5. Фільтр курсів за викладачем");
        System.out.println("6. Фільтр курсів за кредитами");
        System.out.print("Оберіть дію: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Назва курсу: ");
                String name = scanner.nextLine();
                System.out.print("Кількість кредитів: ");
                int credits = scanner.nextInt();
                System.out.print("Введіть ID викладача: ");
                int teacherId = scanner.nextInt();
                Teacher teacher = teacherService.getTeacherById(teacherId);
                if (teacher == null) throw new IllegalArgumentException("Викладача з таким ID немає.");
                courseService.addCourse(name, credits, teacher);
            }
            case 2 -> courseService.printAllCourses();
            case 3 -> {
                System.out.print("ID курсу: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Нова назва: ");
                String name = scanner.nextLine();
                System.out.print("Нові кредити: ");
                int credits = scanner.nextInt();
                System.out.print("Новий ID викладача: ");
                Teacher teacher = teacherService.getTeacherById(scanner.nextInt());
                if (teacher == null) throw new IllegalArgumentException("Викладача з таким ID немає.");
                courseService.updateCourseData(id, name, credits, teacher);
            }
            case 4 -> {
                System.out.print("ID курсу: ");
                courseService.deleteCourse(scanner.nextInt());
            }
            case 5 -> {
                System.out.print("Введіть ID викладача: ");
                courseService.filterCoursesByTeacher(scanner.nextInt());
            }
            case 6 -> {
                System.out.print("Введіть кількість кредитів: ");
                courseService.filterCoursesByCredits(scanner.nextInt());
            }
            default -> System.out.println("Неправильний вибір.");
        }
    }

    private static void handleEnrollmentsMenu() {
        System.out.println("\n--- Меню Зарахувань ---");
        System.out.println("1. Зарахувати студента на курс");
        System.out.println("2. Показати всі зарахування");
        System.out.println("3. Поставити оцінку");
        System.out.println("4. Позначити як оплачено");
        System.out.print("Оберіть дію: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("ID студента: ");
                Student student = studentService.getStudentById(scanner.nextInt());
                if (student == null) throw new IllegalArgumentException("Студента не знайдено.");
                System.out.print("ID курсу: ");
                Course course = courseService.getCourseById(scanner.nextInt());
                if (course == null) throw new IllegalArgumentException("Курс не знайдено.");
                enrollmentService.enrollStudent(student, course);
            }
            case 2 -> enrollmentService.printAllEnrollments();
            case 3 -> {
                System.out.print("ID зарахування: ");
                int id = scanner.nextInt();
                System.out.print("Оцінка (A, B, C, D, F, NA): ");
                String gradeStr = scanner.next().toUpperCase();
                enrollmentService.setGrade(id, Grade.valueOf(gradeStr));
            }
            case 4 -> {
                System.out.print("ID зарахування: ");
                enrollmentService.payForCourse(scanner.nextInt());
            }
            default -> System.out.println("Неправильний вибір.");
        }
    }

    private static void handleReportsMenu() {
        System.out.println("\n--- Звіти / Пошук ---");
        System.out.println("1. Транскрипт студента (GPA)");
        System.out.println("2. Пошук студента за ім'ям або email");
        System.out.println("3. Неоплачені курси");
        System.out.println("4. Топ студентів за GPA");
        System.out.print("Оберіть дію: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("ID студента: ");
                enrollmentService.printStudentTranscript(scanner.nextInt());
            }
            case 2 -> {
                System.out.print("Введіть пошуковий запит: ");
                studentService.searchStudents(scanner.nextLine());
            }
            case 3 -> enrollmentService.printUnpaidEnrollments();
            case 4 -> {
                System.out.print("Введіть кількість студентів (N): ");
                int topN = scanner.nextInt();
                printTopStudents(topN);
            }
            default -> System.out.println("Неправильний вибір.");
        }
    }

    private static void printTopStudents(int topN) {
        Student[] allStudents = studentService.getAllStudents();
        Enrollment[] allEnrollments = enrollmentService.getAllEnrollments();
        int totalEnrollments = enrollmentService.getEnrollmentCount();

        // Arrays to hold scores alongside students
        double[] gpas = new double[allStudents.length];

        for (int i = 0; i < allStudents.length; i++) {
            Student student = allStudents[i];
            Enrollment[] studentEnrs = new Enrollment[100];
            int count = 0;
            for (int j = 0; j < totalEnrollments; j++) {
                if (allEnrollments[j].getStudent().getId() == student.getId()) {
                    studentEnrs[count++] = allEnrollments[j];
                }
            }
            gpas[i] = util.GPAUtils.calculateGPA(studentEnrs, count);
        }


        for (int i = 0; i < allStudents.length - 1; i++) {
            for (int j = 0; j < allStudents.length - i - 1; j++) {
                if (gpas[j] < gpas[j + 1]) {

                    double tempGpa = gpas[j];
                    gpas[j] = gpas[j + 1];
                    gpas[j + 1] = tempGpa;


                    Student tempStudent = allStudents[j];
                    allStudents[j] = allStudents[j + 1];
                    allStudents[j + 1] = tempStudent;
                }
            }
        }

        System.out.println("Топ " + topN + " студентів за GPA:");
        int limit = Math.min(topN, allStudents.length);
        for (int i = 0; i < limit; i++) {
            System.out.printf("%d. %s - GPA: %.2f\n", i + 1, allStudents[i].getName(), gpas[i]);
        }
    }

    private static void seedData() {

        studentService.addStudent("Іван Петренко", "ivan@uni.com", 2, StudentStatus.ACTIVE);
        studentService.addStudent("Марія Коваленко", "maria@uni.com", 1, StudentStatus.ACTIVE);
        studentService.addStudent("Олег Сидоренко", "oleg@uni.com", 3, StudentStatus.ACTIVE);

        teacherService.addTeacher("Оксана Мельник", "oksana@uni.com", TeacherPosition.PROFESSOR);
        teacherService.addTeacher("Василь Шевченко", "vasyl@uni.com", TeacherPosition.LECTURER);

        Teacher t1 = teacherService.getTeacherById(1);
        Teacher t2 = teacherService.getTeacherById(2);

        courseService.addCourse("Математика", 5, t1);
        courseService.addCourse("Програмування", 6, t2);
        courseService.addCourse("Історія", 3, t1);

        Student s1 = studentService.getStudentById(1);
        Student s2 = studentService.getStudentById(2);
        Course c1 = courseService.getCourseById(1);
        Course c2 = courseService.getCourseById(2);

        enrollmentService.enrollStudent(s1, c1);
        enrollmentService.enrollStudent(s1, c2);
        enrollmentService.enrollStudent(s2, c1);

        enrollmentService.setGrade(1, Grade.A);
        enrollmentService.setGrade(2, Grade.B);
        enrollmentService.payForCourse(1);
    }
}