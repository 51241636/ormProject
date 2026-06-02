package lk.orm_project01.dao;

import lk.orm_project01.dao.custom.SuperDAO;

import java.sql.SQLException;
import java.util.List;

public interface CrudDAO<T> extends SuperDAO {
    boolean save(T dto) throws SQLException;
    T find(T dto) throws SQLException;
    boolean delete(T dto) throws SQLException;
    boolean update(T dto) throws SQLException;
    List<T> getAll() throws SQLException;

}
