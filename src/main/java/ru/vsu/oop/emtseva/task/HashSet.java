package ru.vsu.oop.emtseva.task;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class HashSet<T> implements Set<T> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Node<T>[] table;
    private int size = 0;

    static class Node<T> {
        T value;
        Node<T> next;
        Node(T v, Node<T> n) { value = v; next = n; }
    }

    @SuppressWarnings("unchecked")
    public HashSet() {
        table = (Node<T>[]) new Node[DEFAULT_CAPACITY];
    }

    private int index(Object key) {
        int h = (key == null) ? 0 : key.hashCode();
        return (h & 0x7fffffff) % table.length;
    }

    @Override
    public boolean add(T value) {
        if (contains(value)) return false;
        resizeIfNeeded();
        int i = index(value);
        table[i] = new Node<>(value, table[i]);
        size++;
        return true;
    }

    @Override
    public boolean remove(T value) {
        int i = index(value);
        Node<T> cur = table[i], prev = null;
        while (cur != null) {
            if ((cur.value == null && value == null) ||
                    (cur.value != null && cur.value.equals(value))) {
                // вырезаем узел из цепочки
                if (prev == null) table[i] = cur.next;
                else prev.next = cur.next;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    @Override
    public boolean contains(T value) {
        int i = index(value);
        for (Node<T> n = table[i]; n != null; n = n.next) {
            if ((n.value == null && value == null) ||
                    (n.value != null && n.value.equals(value))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        for (int i = 0; i < table.length; i++) {
            table[i] = null;
        }
        size = 0;
    }

    private void resizeIfNeeded() {
        if (size + 1 > table.length * LOAD_FACTOR) {
            resize(table.length * 2);
        }
    }

    @SuppressWarnings("unchecked")
    private void resize(int newCap) {
        Node<T>[] old = table;
        table = (Node<T>[]) new Node[newCap];
        int oldSize = size;
        size = 0;
        for (Node<T> head : old) {
            for (Node<T> n = head; n != null; n = n.next) {
                add(n.value);
            }
        }
        if (size != oldSize) {
            size = oldSize;
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int bucket = -1;       // индекс массива
            Node<T> cur = null;    // текущий узел
            int seen = 0;          // сколько уже отдали значений

            private void advance() {
                while (cur == null && ++bucket < table.length) {
                    cur = table[bucket];
                }
            }

            @Override
            public boolean hasNext() {
                if (seen >= size) return false;
                advance();
                return cur != null;
            }

            @Override
            public T next() {
                advance();
                if (cur == null) throw new NoSuchElementException();
                T v = cur.value;
                cur = cur.next;
                seen++;
                return v;
            }
        };
    }
}
