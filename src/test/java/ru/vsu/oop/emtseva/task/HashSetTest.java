package ru.vsu.oop.emtseva.task;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HashSetTest {

    @Test
    void basicOps() {
        System.out.println("=== Тест basicOps ===");
        Set<String> s = new HashSet<>();
        System.out.println("Множество создано. Сейчас оно пустое: " + s.isEmpty());

        System.out.println("Добавляем элемент 'a'");
        assertTrue(s.add("a"));
        System.out.println("После добавления 'a' множество содержит 'a'? " + s.contains("a"));

        System.out.println("Пробуем добавить 'a' повторно");
        assertFalse(s.add("a"));
        System.out.println("После повторного добавления 'a' размер множества: " + s.size());

        System.out.println("Удаляем элемент 'a'");
        assertTrue(s.remove("a"));
        System.out.println("После удаления 'a' множество содержит 'a'? " + s.contains("a"));
        assertTrue(s.isEmpty());
    }

    @Test
    void nullHandling() {
        System.out.println("\n=== Тест nullHandling ===");
        Set<String> s = new HashSet<>();

        System.out.println("Добавляем null");
        assertTrue(s.add(null));
        System.out.println("Множество содержит null? " + s.contains(null));

        System.out.println("Удаляем null");
        assertTrue(s.remove(null));
        System.out.println("Множество после удаления null пустое? " + s.isEmpty());
    }
}
