package ru.hse.lab1;

import ru.hse.lab1.second.Person;

/**
 * Класс Main — точка входа в программу.
 * Создает объект Person и выводит его информацию.
 * @author Круганова А.М.
 * @version 1.0
 * @since 2026
 */
public class Main {
    /**
     * Главный метод программы.
     */
    public static void main(String[] args) {
        Person person = new Person("Лика", 20);
        person.printInfo();
    }
}
