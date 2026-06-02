package lk.orm_project01.bo.custom;

import lk.orm_project01.TM.TheraphistTM;
import lk.orm_project01.dto.TheropistDTO;

import java.sql.SQLException;
import java.util.List;

public interface TherapistBO extends SuperBO {
    boolean addTherapist(TheropistDTO dto) throws  Exception;
    boolean updateTherapist(TheropistDTO dto) throws  Exception;
    boolean deleteTherapist(TheropistDTO dto) throws  Exception;
    List<TheraphistTM> getAllTherapist()throws SQLException;
    boolean deleteTheraphist(int therapiestId)throws SQLException;
    TheropistDTO searchThraphist(int therapiestId)throws SQLException;
    List<TheropistDTO> getAllUniqueTherapist(int programmeId)throws SQLException;
}
