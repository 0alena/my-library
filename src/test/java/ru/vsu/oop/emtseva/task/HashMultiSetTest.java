package ru.vsu.oop.emtseva.task;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HashMultiSetTest {

    @Test
    void addRemoveCount() {
        System.out.println("=== Тест addRemoveCount ===");
        MultiSet<String> ms = new HashMultiSet<>();

        System.out.println("До добавления элементов: size=" + ms.size() + ", distinct=" + ms.distinctSize());

        ms.add("a", 3);
        ms.add("b");
        System.out.println("После добавления: size=" + ms.size() + ", distinct=" + ms.distinctSize());
        System.out.println("count(a)=" + ms.count("a") + ", count(b)=" + ms.count("b"));

        ms.remove("a", 2);
        System.out.println("После удаления 2 'a': count(a)=" + ms.count("a"));
        ms.remove("a", 5);
        System.out.println("После удаления всех 'a': count(a)=" + ms.count("a"));
        System.out.println("distinctSize=" + ms.distinctSize());
    }

    @Test
    void iteratorYieldsByMultiplicity() {
        System.out.println("\n=== Тест iteratorYieldsByMultiplicity ===");
        MultiSet<Integer> ms = new HashMultiSet<>();
        ms.add(1, 2);
        ms.add(2, 3);

        System.out.println("Множество содержит элементы (по количеству):");
        for (int v : ms) {
            System.out.print(v + " ");
        }
        System.out.println("\nПроверяем, что 1 встречается 2 раза, 2 — 3 раза");
        int c1 = 0, c2 = 0;
        for (int v : ms) {
            if (v == 1) c1++;
            if (v == 2) c2++;
        }
        assertEquals(2, c1);
        assertEquals(3, c2);
    }

    @Test
    void nullAndCollisions() {
        System.out.println("\n=== Тест nullAndCollisions ===");
        MultiSet<String> ms = new HashMultiSet<>();

        ms.add(null, 2);
        System.out.println("После добавления null x2: count(null)=" + ms.count(null));

        ms.remove(null);
        System.out.println("После удаления одного null: count(null)=" + ms.count(null));

        ms.remove(null);
        System.out.println("После удаления всех null: count(null)=" + ms.count(null));
    }
}
