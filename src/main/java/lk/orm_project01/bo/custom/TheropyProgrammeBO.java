package lk.orm_project01.bo.custom;

import lk.orm_project01.dto.TheropyProgrammeDTO;

import java.sql.SQLException;
import java.util.List;

public interface TheropyProgrammeBO extends SuperBO {
    List<TheropyProgrammeDTO> getAllTheropyProgramme()throws SQLException;
    boolean addProgramme(TheropyProgrammeDTO dto) throws  Exception;
    boolean updateProgramme(TheropyProgrammeDTO dto) throws  Exception;
    boolean deleteProgramme(TheropyProgrammeDTO dto) throws  Exception;
    TheropyProgrammeDTO searchProgramme(int id) throws  Exception;
}
