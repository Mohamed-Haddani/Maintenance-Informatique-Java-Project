package dao;

import java.util.List;

public interface CrudDao<T> {
    T create(T obj);
    boolean update(T obj);
    boolean delete(int id);
    T findById(int id);
    List<T> findAll();
}
