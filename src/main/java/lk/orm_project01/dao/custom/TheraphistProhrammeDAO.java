package lk.orm_project01.dao.custom;

import lk.orm_project01.dao.CrudDAO;
import lk.orm_project01.entity.TherapistProgramme;
import lk.orm_project01.entity.TheropyProgramme;

import java.sql.SQLException;
import java.util.List;

public interface TheraphistProhrammeDAO extends CrudDAO<TherapistProgramme> {
    List<TherapistProgramme> getAllUniqueTheraphist(int programmeId) throws SQLException;
    String findProgramme(TherapistProgramme dto) throws SQLException;
    TheropyProgramme findTherapyProgramme(int therapistId) throws SQLException;
}
