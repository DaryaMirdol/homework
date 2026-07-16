package homework;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainStudent {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        students.add(new Student("Иван Иванов", "+7-900-111-11-11", "ИКБО-01-20", 1, List.of(5, 4, 5, 4)));
        students.add(new Student("Петр Петров", "+7-900-222-22-22", "ИКБО-01-20", 1, List.of(2, 2, 2, 2)));
        students.add(new Student("Анна Сидорова", "+7-900-333-33-33", "ИКБО-02-20", 1, List.of(4, 4, 4, 5)));
        students.add(new Student("Олег Смирнов", "+7-900-444-44-44", "ИКБО-03-20", 1, List.of(3, 3, 4, 3)));

        StudentUtils service = new StudentUtils();

        System.out.println("Первый список студентов:");
        service.printStudents(students, 1);

        service.removeBadStudents(students);
        service.transferStudents(students);

        System.out.println("\nВторой список студентов после перевода:");
        service.printStudents(students, 2);

        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иванов", "123-45-67");
        phoneBook.add("Иванов", "111-22-33");
        phoneBook.add("Петров", "555-66-77");
        phoneBook.add("Сидорова", "777-88-99");
        phoneBook.add("Смирнов", "999-00-11");

        System.out.println("\nТелефонная книга:");
        phoneBook.print("Иванов");
        phoneBook.print("Петров");
        phoneBook.print("Сидорова");
        phoneBook.print("Смирнов");
    }
}