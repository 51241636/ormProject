package lk.orm_project01.bo.custom;

import lk.orm_project01.TM.TherapySessionTM;
import lk.orm_project01.dto.TheraphySessionDTO;

import java.util.List;

public interface TheraphistSessionBO extends SuperBO {
    boolean addSession(TheraphySessionDTO theraphySessionDTO) throws Exception;
    boolean updateSession(TheraphySessionDTO theraphySessionDTO,int OldPatientProgrammeId) throws Exception;
    TheraphySessionDTO searchSession(int id) throws Exception;
    void deleteSessions() throws Exception;
    List<TherapySessionTM> getAll()throws Exception;
}
