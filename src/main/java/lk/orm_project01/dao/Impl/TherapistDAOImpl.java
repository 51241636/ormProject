package lk.orm_project01.dao.Impl;

import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.custom.TherapistDAO;
import lk.orm_project01.entity.Therapist;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.util.List;

public class TherapistDAOImpl implements TherapistDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(Therapist dto) throws SQLException {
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
    public Therapist find(Therapist dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try{

            return session.get(Therapist.class, dto.getTherapistId());
        }catch(Exception e){
            throw e;

        }finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Therapist dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try {
            lk.orm_project01.entity.Therapist therapist =session.get(Therapist.class, dto.getTherapistId());
            therapist.setStatus("DeActive");
            session.merge(therapist);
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
    public boolean update(Therapist dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try {
            session.update(dto);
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
    public List<Therapist> getAll() throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {

            return session.createQuery("from Therapist ", Therapist.class).getResultList();
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }

}
