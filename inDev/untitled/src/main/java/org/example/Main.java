package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

// Простой класс-модель для проверки
class Student {
    String name;
    int course;
    double averageGrade;

    public Student(String name, int course, double averageGrade) {
        this.name = name;
        this.course = course;
        this.averageGrade = averageGrade;
    }
}

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Иван Иванов", 2, 4.85);

        // Используем класс из внешней библиотеки Gson, скачанной через Maven
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(student);
        System.out.println("Результат сериализации в JSON:");
        System.out.println(json);
    }
}

