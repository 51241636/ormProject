package lk.orm_project01.dao.Impl;

//import jakarta.persistence.Query;
import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.custom.PatientDAO;
import lk.orm_project01.entity.Patient;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;


import java.sql.SQLException;
import java.util.List;

public class PatientDAOImpl implements PatientDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(Patient dto) throws SQLException {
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
    public Patient find(Patient dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {

            return session.get(Patient.class, dto.getId());
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Patient dto) throws SQLException {
        Session session=factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try{
            Query query = session.createQuery("UPDATE Patient p SET p.activeStatus = :status WHERE p.id = :id");
            query.setParameter("status", dto.getActiveStatus());
            query.setParameter("id", dto.getId());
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
    public boolean update(Patient dto) throws SQLException {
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
    public List<Patient> getAll() throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
       try{

           return session.createQuery("from Patient ", Patient.class).getResultList();
       }catch(Exception e){
           e.printStackTrace();
           return null;
       }finally {
           session.close();
       }

    }

    public Patient getPatient(int patientId) throws  SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        org.hibernate.Transaction transaction =session.beginTransaction();
        try{
            jakarta.persistence.Query query =session.createQuery(
                    "SELECT p FROM Patient p " +
                            "LEFT JOIN FETCH p.patientProgrammes pp " +
                            "LEFT JOIN FETCH pp.payments " +
                            "WHERE p.id = :id",
                    Patient.class
            );
            query.setParameter("id", patientId);
            Patient patient = (Patient) query.getSingleResult();
            transaction.commit();
            return patient;

        }catch(Exception e){
            transaction.rollback();
            e.printStackTrace();
            return null;
        }finally {
            session.close();
        }

    }


}
