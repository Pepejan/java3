package com.education.ztu.game;

public class Game {
    public static void main(String[] args) {
        System.out.println("=== ЗАВДАННЯ 2: ДЕМОНСТРАЦІЯ GENERICS ===\n");

        Schoolar schoolar1 = new Schoolar("Ivan", 13);
        Schoolar schoolar2 = new Schoolar("Mariya", 15);
        Schoolar schoolar3 = new Schoolar("Sergey", 12);
        Schoolar schoolar4 = new Schoolar("Olga", 14);

        Student student1 = new Student("Mykola", 20);
        Student student2 = new Student("Viktoria", 21);
        Student student3 = new Student("Anna", 19);

        Employee employee1 = new Employee("Andriy", 28);
        Employee employee2 = new Employee("Oksana", 25);

        System.out.println("--- Створення команд ---\n");

        Team<Schoolar> schoolarTeam1 = new Team<>("Dragon");
        schoolarTeam1.addNewParticipant(schoolar1);
        schoolarTeam1.addNewParticipant(schoolar2);

        Team<Schoolar> schoolarTeam2 = new Team<>("Rozumnyky");
        schoolarTeam2.addNewParticipant(schoolar3);
        schoolarTeam2.addNewParticipant(schoolar4);

        Team<Student> studentTeam1 = new Team<>("Vpered");
        studentTeam1.addNewParticipant(student1);
        studentTeam1.addNewParticipant(student2);

        Team<Student> studentTeam2 = new Team<>("Energiya");
        studentTeam2.addNewParticipant(student3);

        Team<Employee> employeeTeam = new Team<>("Robotyagi");
        employeeTeam.addNewParticipant(employee1);
        employeeTeam.addNewParticipant(employee2);

        System.out.println("\n--- Гри між командами ---\n");

        schoolarTeam1.playWith(schoolarTeam2);

        studentTeam1.playWith(studentTeam2);

        System.out.println("\n--- Демонстрація обмежень ---");
        System.out.println("✓ Команди школярів можуть грати тільки з командами школярів");
        System.out.println("✓ Команди студентів можуть грати тільки з командами студентів");
        System.out.println("✓ Команди працівників можуть грати тільки з командами працівників");
        System.out.println("✗ Неможливо додати студента до команди школярів");
        System.out.println("✗ Неможливо додати працівника до команди студентів");

        System.out.println("\n=== Generics працюють правильно! ===");
    }
}