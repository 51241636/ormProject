package lk.orm_project01.dao.Impl;

import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.custom.TheraphistProhrammeDAO;
import lk.orm_project01.entity.TherapistProgramme;
import lk.orm_project01.entity.TheropyProgramme;
import org.hibernate.Session;

import java.sql.SQLException;
import java.util.List;

public class TherapistProgrammeDAOImpl implements TheraphistProhrammeDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(TherapistProgramme dto) throws SQLException {
        return false;
    }

    @Override
    public TherapistProgramme find(TherapistProgramme dto) throws SQLException {
        Session session= factoryConfiguration.getSessionFactory();
        try {

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }
       return null;
    }

    @Override
    public boolean delete(TherapistProgramme dto) throws SQLException {
        return false;
    }

    @Override
    public boolean update(TherapistProgramme dto) throws SQLException {
        Session session=factoryConfiguration.getSessionFactory();
        org.hibernate.Transaction transaction =session.beginTransaction();
        try {
            jakarta.persistence.Query query =session.createQuery("update TherapistProgramme tp SET tp.theropyProgramme=:therapyProgramme where tp.therapist.id=:id");
            query.setParameter("therapyProgramme",dto.getTheropyProgramme());
            query.setParameter("id",dto.getTherapist().getTherapistId());
            query.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
        return false;
    }

    @Override
    public List<TherapistProgramme> getAll() throws SQLException {

        return List.of();
    }



    @Override
    public List<TherapistProgramme> getAllUniqueTheraphist(int programmeId) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try {
            return session.createQuery("from TherapistProgramme WHERE theropyProgramme.id =:id", TherapistProgramme.class).setParameter("id",programmeId).getResultList();
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }finally {
            session.close();
        }


    }

    @Override
    public String findProgramme(TherapistProgramme dto) throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try{
            return session.createQuery("SELECT t.theropyProgramme.theropyProgrammeName  from TherapistProgramme  t where t.therapist.therapistId=:id",String.class).setParameter("id",dto.getTherapist().getTherapistId()).getSingleResult();
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    @Override
    public TheropyProgramme findTherapyProgramme(int therapistId) throws SQLException {
        Session session= factoryConfiguration.getSessionFactory();
        try {
           return session.createQuery("select thp.theropyProgramme FROM TherapistProgramme thp WHERE thp.therapist.id= :id",TheropyProgramme.class).setParameter("id",therapistId).getSingleResult();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }
        return null;
    }
}
