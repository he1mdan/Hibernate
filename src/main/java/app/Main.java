package app;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();

        System.out.println("--- 1. Створення студента та домашки ---");
        Student student = new Student();
        student.setFirstName("Ivan");
        student.setLastName("Petrov");
        student.setEmail("ivan.petrov@example.com");

        Homework hw1 = new Homework();
        hw1.setDescription("Lesson 1: Hibernate Intro");
        hw1.setDeadline(LocalDate.now().plusDays(7));
        hw1.setMark(12);

        Homework hw2 = new Homework();
        hw2.setDescription("Lesson 2: OneToMany Mapping");
        hw2.setDeadline(LocalDate.now().plusDays(14));
        hw2.setMark(10);

        student.addHomework(hw1);
        student.addHomework(hw2);

        dao.save(student);
        System.out.println("Студента збережено з ID: " + student.getId());

        System.out.println("\n--- 2. Пошук студента за ID ---");
        Student foundStudent = dao.findById(student.getId());
        System.out.println("Знайдено: " + foundStudent);
        System.out.println("Домашки студента: " + foundStudent.getHomeworks());

        System.out.println("\n--- 3. Пошук за Email ---");
        Student emailStudent = dao.findByEmail("ivan.petrov@example.com");
        System.out.println("Знайдено за email: " + emailStudent.getFirstName());

        System.out.println("\n--- 4. Оновлення даних ---");
        foundStudent.setLastName("Ivanov");
        dao.update(foundStudent);
        System.out.println("Прізвище оновлено на Ivanov");

        System.out.println("\n--- 5. Список всіх студентів ---");
        List<Student> all = dao.findAll();
        for (Student s : all) {
            System.out.println(s);
        }

        System.out.println("\n--- 6. Видалення ---");
        dao.deleteById(student.getId());
        System.out.println("Студента видалено");

        Student deleted = dao.findById(student.getId());
        System.out.println("Пошук після видалення (має бути null): " + deleted);
    }
}