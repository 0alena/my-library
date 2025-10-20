package ru.vsu.oop.emtseva.task;

import java.util.Iterator;

public interface MultiSet<T> extends Iterable<T> {
    int add(T value);
    int add(T value, int count);
    int remove(T value);
    int remove(T value, int count);
    int count(T value);
    int distinctSize();
    int size();
    boolean contains(T value);
    void clear();
    @Override Iterator<T> iterator();
}
