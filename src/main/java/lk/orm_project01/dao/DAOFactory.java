package lk.orm_project01.dao;

import lk.orm_project01.dao.Impl.*;
import lk.orm_project01.dao.custom.SuperDAO;

public class DAOFactory {
    private static DAOFactory instance;
    private DAOFactory(){}
    public static DAOFactory getInstance(){
        return   instance==null? instance=new  DAOFactory():instance;
    }
    public enum DAOTypes{
        PATIENT,
        TheropyProgrammeDAO,
        PaymentDAO,
        TherapistDAO,
        PatientProgrammeDAO,
        TheraphistSessionDAO,
        TherapistProgrammeDAO,
        RegisterDAO

//        TherapistProgrammeDAO,
    }
    public SuperDAO getDAO(DAOTypes daoType){
        switch (daoType){
            case PATIENT:
                return new PatientDAOImpl();
                case TheropyProgrammeDAO:
                    return new TheropyProgrammeDAOImpl();
            case PaymentDAO:
                return new PaymentDAOImpl();
                case TherapistDAO:
                    return new TherapistDAOImpl();
            case PatientProgrammeDAO:
                return new PatientProgrammeDAOImpl();
                case TheraphistSessionDAO:
                    return new TheraphistSessionDAOImpl();
                    case TherapistProgrammeDAO:
                        return new TherapistProgrammeDAOImpl();
            case RegisterDAO:
                return new RegisterDAOImpl();

        }
        return null;
    }
}
