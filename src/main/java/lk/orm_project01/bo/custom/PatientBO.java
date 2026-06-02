package lk.orm_project01.bo.custom;

import lk.orm_project01.dto.PatientDTO;

import java.util.List;

public interface PatientBO extends SuperBO {
    boolean addPatient(PatientDTO dto) throws  Exception;
    boolean updatePatient(PatientDTO dto) throws  Exception;
    boolean deletePatient(PatientDTO dto) throws  Exception;
    PatientDTO searchPatient(int patientId) throws Exception;
    List<PatientDTO> getAllPatient()throws Exception;
}
