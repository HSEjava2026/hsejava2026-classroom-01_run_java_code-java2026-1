package ru.hse.labs;
import ru.hse.labs.second.Person;

/**
 * Создала класс создающий конкретную персону и выводящий ее данные
 *
 * @author Анастасия
 * @version 1.0
 * @since 2026
 */

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Настя", 20);

        System.out.println(person.getName());
        System.out.println(person.getAge());

    }
}
