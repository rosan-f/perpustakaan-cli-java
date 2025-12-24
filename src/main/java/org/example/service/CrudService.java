package org.example.service;

import java.util.List;


public interface CrudService<T> {
    void create(T entity);
    T getById(int id);
    List<T> getAll();
    void update(T entity);
    void delete(int id);
}