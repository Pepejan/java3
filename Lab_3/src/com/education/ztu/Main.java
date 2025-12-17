package com.education.ztu;

import com.education.ztu.game.*;

public class Main {

    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("=== ЗАВДАННЯ 3: ДЕМОНСТРАЦІЯ КЛОНУВАННЯ ===\n");

        Schoolar schoolar1 = new Schoolar("Ivan", 13);
        Student student1 = new Student("Mykola", 20);
        Employee employee1 = new Employee("Andriy", 28);

        System.out.println("--- Оригінальні учасники ---");
        System.out.println(schoolar1);
        System.out.println(student1);
        System.out.println(employee1);

        System.out.println("\n--- Клоновані учасники ---");
        Schoolar schoolarClone = (Schoolar) schoolar1.clone();
        Student studentClone = (Student) student1.clone();
        Employee employeeClone = (Employee) employee1.clone();

        System.out.println(schoolarClone);
        System.out.println(studentClone);
        System.out.println(employeeClone);

        System.out.println("\n--- Демонстрація hashCode ---");
        System.out.println("schoolar1.hashCode(): " + schoolar1.hashCode());
        System.out.println("schoolarClone.hashCode(): " + schoolarClone.hashCode());

        System.out.println("\n--- Демонстрація equals ---");
        System.out.println("schoolar1.equals(schoolarClone): " + schoolar1.equals(schoolarClone));
        System.out.println("schoolar1 == schoolarClone: " + (schoolar1 == schoolarClone));

        schoolarClone.setName("Petro");
        System.out.println("\nПісля зміни імені клону:");
        System.out.println("schoolar1: " + schoolar1);
        System.out.println("schoolarClone: " + schoolarClone);
        System.out.println("schoolar1.equals(schoolarClone): " + schoolar1.equals(schoolarClone));

         System.out.println("\n--- Демонстрація глибокого клонування команди ---");
        Team<Schoolar> originalTeam = new Team<>("Dragon");
        originalTeam.addNewParticipant(new Schoolar("Ivan", 13));
        originalTeam.addNewParticipant(new Schoolar("Mariya", 15));

        System.out.println("\nОригінальна команда:");
        for (Schoolar s : originalTeam.getParticipants()) {
            System.out.println("  " + s);
        }

        Team<Schoolar> clonedTeam = new Team<>(originalTeam);
        clonedTeam.setName("Dragon Clone");

        System.out.println("\nКлонована команда:");
        for (Schoolar s : clonedTeam.getParticipants()) {
            System.out.println("  " + s);
        }

        originalTeam.getParticipants().get(0).setName("Ivan Modified");

        System.out.println("\nПісля зміни учасника в оригінальній команді:");
        System.out.println("Оригінальна команда:");
        for (Schoolar s : originalTeam.getParticipants()) {
            System.out.println("  " + s);
        }
        System.out.println("Клонована команда (незмінна):");
        for (Schoolar s : clonedTeam.getParticipants()) {
            System.out.println("  " + s);
        }

        System.out.println("\n--- Клонування через статичний метод ---");
        Team<Student> studentTeam = new Team<>("Students");
        studentTeam.addNewParticipant(new Student("Olga", 21));
        Team<Student> staticClone = Team.deepClone(studentTeam);
        staticClone.setName("Students Clone");
        System.out.println("Оригінал: " + studentTeam.getName());
        System.out.println("Клон: " + staticClone.getName());
    }
}