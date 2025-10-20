package ru.vsu.oop.emtseva.task;

import java.util.Iterator;

public interface Set<T> extends Iterable<T> {
    boolean add(T value);
    boolean remove(T value);
    boolean contains(T value);
    int size();
    boolean isEmpty();
    void clear();
    Iterator<T> iterator();
}
