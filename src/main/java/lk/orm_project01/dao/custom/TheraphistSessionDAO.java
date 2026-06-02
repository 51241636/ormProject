package lk.orm_project01.dao.custom;

import lk.orm_project01.dao.CrudDAO;
import lk.orm_project01.entity.TheropySession;

public interface TheraphistSessionDAO extends CrudDAO<TheropySession> {
    void deleteExpiredSessions()throws Exception;
}
