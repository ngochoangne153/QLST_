package com.supermarket.interfaces;

import java.util.List;

public interface IQuanLy<T> {
    void add(T item);
    void update(int id, T item);
    void delete(int id);
    T getById(int id);
    List<T> getAll();
}

