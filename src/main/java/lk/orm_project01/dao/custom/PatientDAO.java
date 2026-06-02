package lk.orm_project01.dao.custom;

import lk.orm_project01.dao.CrudDAO;
import lk.orm_project01.entity.Patient;

import java.sql.SQLException;

public interface PatientDAO extends CrudDAO<Patient> {
    Patient getPatient(int patientId) throws SQLException;
}
