package com.mamzo.panierclient.Repository;

import java.util.List;

public interface GenericDAO<T> {
    void save(T entity);
    void update(T entity);
    void delete(T entity);
    List<T> getAll();

}
