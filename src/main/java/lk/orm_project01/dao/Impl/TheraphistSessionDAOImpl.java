package lk.orm_project01.dao.Impl;

import lk.orm_project01.config.FactoryConfiguration;

import lk.orm_project01.dao.custom.TheraphistSessionDAO;
import lk.orm_project01.entity.TheropySession;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TheraphistSessionDAOImpl implements TheraphistSessionDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(TheropySession dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try {
            session.persist(dto);
            transaction.commit();
            return true;
        }catch (Exception e){
            transaction.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public TheropySession find(TheropySession dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {

            return session.get(TheropySession.class, dto.getTheropySessionId());
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }

    }

    @Override
    public boolean delete(TheropySession dto) throws SQLException {
        return false;
    }

    @Override
    public boolean update(TheropySession dto) throws SQLException {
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
    public List<TheropySession> getAll() throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try{
            return session.createQuery("from TheropySession ", TheropySession.class).getResultList();
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }finally {
            session.close();
        }

    }


    @Override
    public void deleteExpiredSessions() throws Exception {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try{
            List<TheropySession> theropySession =session.createQuery("from TheropySession ", TheropySession.class).getResultList();
            for(TheropySession theropySession1:theropySession){
                LocalDate date = theropySession1.getDate();
                if(LocalDate.now().isAfter(date)){
                    session.delete(theropySession1);

                }
            }
            transaction.commit();
        }catch (Exception e){
            e.printStackTrace();
            transaction.rollback();
        }finally {
            session.close();
        }
    }
}
