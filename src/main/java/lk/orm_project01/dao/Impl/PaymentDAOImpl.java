package lk.orm_project01.dao.Impl;

import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.custom.PaymentDAO;
import lk.orm_project01.entity.Payment;
import org.hibernate.Session;

import java.sql.SQLException;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean save(Payment dto) throws SQLException {
        return false;
    }

    @Override
    public Payment find(Payment dto) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(Payment dto) throws SQLException {
        return false;
    }

    @Override
    public boolean update(Payment dto) throws SQLException {
        return false;
    }

    @Override
    public List<Payment> getAll() throws SQLException {
        Session session =factoryConfiguration.getSessionFactory();
        try{
            return session.createQuery("from Payment", Payment.class).getResultList();
        }catch (Exception e){
            return null;
        }finally {
            session.close();
        }
    }


    @Override
    public double getDownPayment(int PatientProgrammeId) {
        Session session =factoryConfiguration.getSessionFactory();
        try{
            return session.createQuery("SELECT p.amount FROM Payment p WHERE p .patientProgramme.id=:id",Double.class).setParameter("id", PatientProgrammeId).getSingleResult();
        }catch(Exception e){
            e.printStackTrace();
            return 0;
        }finally {
            session.close();
        }
    }
    @Override
    public boolean updatePayment(int patientProgrammeId,double balance) {
        Session session =factoryConfiguration.getSessionFactory();
        org.hibernate.Transaction transaction =session.beginTransaction();
        try{
            System.out.println(patientProgrammeId);
            lk.orm_project01.entity.Payment payment =session.createQuery("from Payment p where p.patientProgramme.PatientProgrammeId = :id",Payment.class).setParameter("id", patientProgrammeId).getSingleResult();
            payment.setAmount(balance+payment.getAmount());
            payment.setStatus("Completed");
            session.merge(payment);
            transaction.commit();
            return true;
        }catch(Exception e){
            e.printStackTrace();
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

}
