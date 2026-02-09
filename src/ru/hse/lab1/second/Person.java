package ru.hse.lab1.second;

/**
 * Класс Person — описывает человека.
 * @author Круганова А.М.
 * @version 1.0
 * @since 2026
 */
public class Person {
    private String name;
    private int age;

    /**
     * Конструктор для создания объекта Person.
     * @param name Имя человека
     * @param age Возраст человека
     */
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Выводит информацию о человеке в консоль.
     */
    public void printInfo() {
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);
    }
}
