package lk.orm_project01.dao.Impl;

import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.custom.TheropyProgrammeDAO;
import lk.orm_project01.entity.TheropyProgramme;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;

public class TheropyProgrammeDAOImpl implements TheropyProgrammeDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(TheropyProgramme dto) throws SQLException {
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
    public TheropyProgramme find(TheropyProgramme dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {

            return session.get(TheropyProgramme.class, dto.getTheropyProgrammeId());
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean delete(TheropyProgramme dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try {
            Query query = session.createQuery("UPDATE TheropyProgramme t SET t.activeStatus = :status WHERE t.theropyProgrammeId = :id");
            query.setParameter("status", dto.getActiveStatus());
            query.setParameter("id", dto.getTheropyProgrammeId());
            query.executeUpdate();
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
    public boolean update(TheropyProgramme dto) throws SQLException {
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
    public List<TheropyProgramme> getAll() throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {

            return session.createQuery("from TheropyProgramme", TheropyProgramme.class).getResultList();
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }

}
