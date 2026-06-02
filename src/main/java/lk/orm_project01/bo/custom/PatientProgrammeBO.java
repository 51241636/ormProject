package lk.orm_project01.bo.custom;

import lk.orm_project01.dto.PatientProgrammeDTO;

import java.sql.SQLException;
import java.util.List;

public interface PatientProgrammeBO extends SuperBO {
    List<PatientProgrammeDTO> getAllPatientProgramme() throws SQLException;
    double getAvailableBalance(int patientProgrammeId,int programmeId) throws SQLException;
}
