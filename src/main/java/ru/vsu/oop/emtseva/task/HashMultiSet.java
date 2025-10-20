package ru.vsu.oop.emtseva.task;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class HashMultiSet<T> implements MultiSet<T> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Entry<T>[] table;
    private int distinct = 0;  // сколько разных элементов
    private int total = 0;     // сколько всего (с повторами)

    // узел списка для цепочек
    static class Entry<T> {
        T value;
        int count;
        Entry<T> next;
        Entry(T v, int c, Entry<T> n) {
            value = v;
            count = c;
            next = n;
        }
    }

    @SuppressWarnings("unchecked")
    public HashMultiSet() {
        table = (Entry<T>[]) new Entry[DEFAULT_CAPACITY];
    }


    private int index(Object key) {
        int h = (key == null) ? 0 : key.hashCode();
        return (h & 0x7fffffff) % table.length;
    }


    private Entry<T> find(int i, Object value) {
        for (Entry<T> e = table[i]; e != null; e = e.next) {
            if ((e.value == null && value == null) ||
                    (e.value != null && e.value.equals(value))) {
                return e;
            }
        }
        return null;
    }

    private void resizeIfNeeded() {
        if (distinct + 1 > table.length * LOAD_FACTOR) {
            resize(table.length * 2);
        }
    }

    @SuppressWarnings("unchecked")
    private void resize(int newCap) {
        Entry<T>[] old = table;
        table = (Entry<T>[]) new Entry[newCap];
        int oldTotal = total;
        int oldDistinct = distinct;
        total = 0;
        distinct = 0;
        for (Entry<T> head : old) {
            for (Entry<T> e = head; e != null; e = e.next) {
                add(e.value, e.count);
            }
        }
        if (total != oldTotal || distinct != oldDistinct) {
            total = oldTotal;
            distinct = oldDistinct;
        }
    }

    @Override
    public int add(T value) {
        return add(value, 1);
    }

    @Override
    public int add(T value, int count) {
        if (count <= 0) return this.count(value);
        int i = index(value);
        Entry<T> e = find(i, value);
        if (e == null) {
            resizeIfNeeded();
            e = new Entry<>(value, 0, table[i]);
            table[i] = e;
            distinct++;
        }
        e.count += count;
        total += count;
        return e.count;
    }

    @Override
    public int remove(T value) {
        return remove(value, 1);
    }

    @Override
    public int remove(T value, int count) {
        if (count <= 0) return this.count(value);
        int i = index(value);
        Entry<T> e = table[i], prev = null;
        while (e != null) {
            if ((e.value == null && value == null) ||
                    (e.value != null && e.value.equals(value))) {
                int removed = Math.min(count, e.count);
                e.count -= removed;
                total -= removed;
                if (e.count == 0) {
                    if (prev == null) table[i] = e.next;
                    else prev.next = e.next;
                    distinct--;
                }
                return Math.max(0, e.count);
            }
            prev = e;
            e = e.next;
        }
        return 0;
    }

    @Override
    public int count(T value) {
        Entry<T> e = find(index(value), value);
        return e == null ? 0 : e.count;
    }

    @Override
    public int distinctSize() {
        return distinct;
    }

    @Override
    public int size() {
        return total;
    }

    @Override
    public boolean contains(T value) {
        return count(value) > 0;
    }

    @Override
    public void clear() {
        for (int i = 0; i < table.length; i++) {
            table[i] = null;
        }
        total = 0;
        distinct = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int bucket = -1;
            Entry<T> cur = null;
            int left = 0;

            private void move() {
                while (cur == null && ++bucket < table.length) {
                    cur = table[bucket];
                }
            }

            @Override
            public boolean hasNext() {
                if (left > 0) return true;
                move();
                return cur != null;
            }

            @Override
            public T next() {
                if (left == 0) {
                    move();
                    if (cur == null) throw new NoSuchElementException();
                    left = cur.count;
                }
                left--;
                T v = cur.value;
                if (left == 0) cur = cur.next;
                return v;
            }
        };
    }
}
