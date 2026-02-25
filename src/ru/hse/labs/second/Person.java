package ru.hse.labs.second;

/**
 * Создала класс Person, описывающий какие характеристики могут быть у персоны
 *
 * @author Анастасия
 * @version 1.0
 * @since 2026
 */

public class Person {
    /**
     * имя
     */
    public String name;
    /**
     * возраст
     */
    public int age;

    /**
     * Конструктор создания объекта person
     *
     * @param name имя объекта
     * @param age возраст объекта
     */

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Метод получения имени объекта
     *
     * @return имя
     */

    public String getName() {
        return name;
    }

    /**
     * Установка имени
     *
     * @param name новое имя
     */

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Метод получения возраста
     *
     * @return возраст
     */

    public int getAge() {
        return age;
    }

    /**
     * Установка возраста
     *
     * @param age новый возраст
     */

    public void setAge(int age) {
        this.age = age;
    }
}


