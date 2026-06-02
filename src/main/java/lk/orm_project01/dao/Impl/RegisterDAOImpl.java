package lk.orm_project01.dao.Impl;

import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.custom.RegisterDAO;
import lk.orm_project01.entity.Register;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.util.List;

public class RegisterDAOImpl implements RegisterDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(Register dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try {
            session.persist(dto);
            transaction.commit();
            return true;
        }catch (Exception e){
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public Register find(Register dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {

            return session.get(Register.class, dto.getUserName());
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Register dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try {
            session.delete(dto);
            transaction.commit();
            return true;
        }catch (Exception e){
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean update(Register dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try {
            session.merge(dto);
            transaction.commit();
            return true;
        }catch (Exception e){
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public List<Register> getAll() throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        return session.createQuery("from Register ", Register.class).getResultList();
    }


}
