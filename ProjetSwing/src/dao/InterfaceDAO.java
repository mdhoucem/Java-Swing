package dao;

import java.util.List;

public interface InterfaceDAO<T>{
    void add(T object);
    void delete(T object);
    void update(T object);
    List<T> getAll() ;
    T getById(int id);
}