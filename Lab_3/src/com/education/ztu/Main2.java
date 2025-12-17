package com.education.ztu;

import com.education.ztu.game.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {
        System.out.println("=== ЗАВДАННЯ 4: ДЕМОНСТРАЦІЯ ПОРІВНЯННЯ ===\n");

        Team<Participant> mixedTeam = new Team<>("Mixed Team");
        List<Participant> participants = new ArrayList<>();

        participants.add(new Schoolar("Sergey", 12));
        participants.add(new Student("Anna", 19));
        participants.add(new Employee("Boris", 30));
        participants.add(new Schoolar("Olga", 14));
        participants.add(new Student("Viktor", 22));
        participants.add(new Employee("Diana", 27));
        participants.add(new Schoolar("Ivan", 13));
        participants.add(new Student("Mykola", 20));

        System.out.println("--- Несортований список учасників ---");
        for (Participant p : participants) {
            System.out.println(p);
        }

        System.out.println("\n--- Сортування по імені (Comparable) ---");
        Collections.sort(participants);
        for (Participant p : participants) {
            System.out.println(p);
        }

        System.out.println("\n--- Сортування по віку (AgeComparator) ---");
        Collections.sort(participants, new AgeComparator());
        for (Participant p : participants) {
            System.out.println(p);
        }

        System.out.println("\n--- Сортування з пріоритетом (спочатку ім'я, потім вік) ---");
        Comparator<Participant> nameAndAgeComparator = Comparator
                .comparing(Participant::getName)
                .thenComparingInt(Participant::getAge);

        Collections.sort(participants, nameAndAgeComparator);
        for (Participant p : participants) {
            System.out.println(p);
        }

        System.out.println("\n--- Сортування по віку (від старшого до молодшого) ---");
        Collections.sort(participants, new AgeComparator().reversed());
        for (Participant p : participants) {
            System.out.println(p);
        }


        System.out.println("\n--- Сортування учасників команди ---");
        Team<Schoolar> schoolarTeam = new Team<>("Young Dragons");
        schoolarTeam.addNewParticipant(new Schoolar("Zoya", 15));
        schoolarTeam.addNewParticipant(new Schoolar("Alex", 13));
        schoolarTeam.addNewParticipant(new Schoolar("Maria", 14));

        System.out.println("\nДо сортування:");
        for (Schoolar s : schoolarTeam.getParticipants()) {
            System.out.println("  " + s);
        }

        Collections.sort(schoolarTeam.getParticipants());
        System.out.println("\nПісля сортування по імені:");
        for (Schoolar s : schoolarTeam.getParticipants()) {
            System.out.println("  " + s);
        }

        schoolarTeam.getParticipants().sort(new AgeComparator());
        System.out.println("\nПісля сортування по віку:");
        for (Schoolar s : schoolarTeam.getParticipants()) {
            System.out.println("  " + s);
        }
    }
}