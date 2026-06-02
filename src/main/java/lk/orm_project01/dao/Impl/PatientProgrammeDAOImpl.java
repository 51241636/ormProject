package lk.orm_project01.dao.Impl;

import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.custom.PatientProgrammeDAO;
import lk.orm_project01.entity.PatientProgramme;
import lk.orm_project01.entity.TheropyProgramme;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.util.List;



public class PatientProgrammeDAOImpl implements PatientProgrammeDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(PatientProgramme dto) throws SQLException {
        return false;
    }

    @Override
    public PatientProgramme find(PatientProgramme dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {

            return session.get(PatientProgramme.class, dto.getPatientProgrammeId());
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean delete(PatientProgramme dto) throws SQLException {
        return false;
    }

    @Override
    public boolean update(PatientProgramme dto) throws SQLException {
        return false;
    }

    @Override
    public List<PatientProgramme> getAll() throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try{
            return session.createQuery("from PatientProgramme ", PatientProgramme.class).getResultList();
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }



    @Override
    public double searchFee(int patientProgrammeId) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try{

            PatientProgramme patientProgramme=session.get(PatientProgramme.class,patientProgrammeId);
            System.out.println(patientProgramme.getTheropyProgramme().getFee() + "patient programme DAO IMPLE");
            return patientProgramme.getTheropyProgramme().getFee();
        }catch(Exception e){
            e.printStackTrace();
            return 0;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean updateSessionBook(int patientProgrammeId) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try{
            PatientProgramme patientProgramme=session.get(PatientProgramme.class,patientProgrammeId);
            jakarta.persistence.Query query =session.createQuery("update PatientProgramme pp SET pp.sessionBook=:status where pp.id=:id");
            query.setParameter("status",true);
            query.setParameter("id",patientProgramme.getPatientProgrammeId());
            query.executeUpdate();
            transaction.commit();
            return true;

        }catch(Exception e){
            transaction.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }

    }

    @Override
    public boolean updateOldSessionBook(int patientProgrammeId) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        Transaction transaction = session.beginTransaction();
        try{
            PatientProgramme patientProgramme=session.get(PatientProgramme.class,patientProgrammeId);
            patientProgramme.setSessionBook(false);
            session.merge(patientProgramme);
            transaction.commit();
            return true;

        }catch(Exception e){
            transaction.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }
    }
    @Override
    public TheropyProgramme findTherapyProgramme(int patientId) throws SQLException{
        Session session= factoryConfiguration.getSessionFactory();
        try {
            return session.createQuery("select pp.theropyProgramme FROM PatientProgramme pp WHERE pp.patient.id= :id",TheropyProgramme.class).setParameter("id",patientId).getSingleResult();
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }finally {
            session.close();
        }
    }

}
