package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClassRegister {
    public static void main(String[] args) {

        // part 1
        List<String> students = new ArrayList<>();

        students.add("Viktor");
        students.add("Kolya");
        students.add("Max");
        students.add("Aleksandra");
        students.add("Ksenia");

        for (String student : students) {
            System.out.println(student);
        }

        students.remove("Ksenia");

        System.out.println(students.size());

        System.out.println(students.contains("Ksenia"));
        System.out.println(students.contains("Max"));

        // part 2
        Map<String, Integer> grades = new HashMap<>();

        grades.put("Viktor", 10);
        grades.put("Kolya", 9);
        grades.put("Max", 8);
        grades.put("Aleksandra", 7);
        grades.put("Ksenia", 6);

        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        grades.put("Viktor", 11);
        System.out.println(grades.get("Viktor"));

        int sum = 0;

        for (Integer grade : grades.values()) {
            sum += grade;
        }

        if (!grades.isEmpty()) {
            double average = (double) sum / grades.size();
            System.out.println("Средний балл класса: " + average);
        } else {
            System.out.println("В классе нет учеников");
        }

        String bestStudent = null;
        int maxGrade = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : grades.entrySet()) {

            if (entry.getValue() > maxGrade) {
                maxGrade = entry.getValue();
                bestStudent = entry.getKey();
            }
        }

        if (bestStudent != null) {
            System.out.println("Лучший ученик: " + bestStudent + ", оценка: " + maxGrade);
        } else {
            System.out.println("Список учеников пуст");
        }

    }
}
