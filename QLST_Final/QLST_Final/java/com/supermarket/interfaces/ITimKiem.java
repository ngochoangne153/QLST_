package com.supermarket.interfaces;

import java.util.List;

public interface ITimKiem<T> {
    T timTheoId(int id);
    List<T> timTheoTen(String ten);
}

