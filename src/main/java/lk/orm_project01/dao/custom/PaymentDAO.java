package lk.orm_project01.dao.custom;


import lk.orm_project01.dao.CrudDAO;
import lk.orm_project01.entity.Payment;

import java.sql.SQLException;

public interface PaymentDAO extends CrudDAO<Payment> {
    double getDownPayment(int PatientProgrammeId);
    boolean updatePayment(int patientProgrammeId,double balance)throws SQLException;
}
