package lk.orm_project01.dao.custom;

import lk.orm_project01.dao.CrudDAO;
import lk.orm_project01.entity.PatientProgramme;
import lk.orm_project01.entity.TheropyProgramme;

import java.sql.SQLException;

public interface PatientProgrammeDAO extends CrudDAO<PatientProgramme> {
    double searchFee(int patientProgrammeId)throws SQLException;
    boolean  updateSessionBook(int patientProgrammeId) throws SQLException;
    boolean  updateOldSessionBook(int patientProgrammeId) throws SQLException;
    TheropyProgramme findTherapyProgramme(int patientId) throws SQLException;
}
