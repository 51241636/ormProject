package lk.orm_project01.bo;

import lk.orm_project01.bo.custom.SuperBO;
import lk.orm_project01.bo.impl.*;

public class BOFactory {
    private static BOFactory instance;
    private BOFactory() {
    }
    public static BOFactory getInstance() {
        return instance==null ?instance=new BOFactory():instance;
    }
    public enum BO{
        PATIENTBO,
        TheropyProgramme,
        PaymentBO,
        TherapistBO,
        PatientProgrammeBO,
        TheraphistSessionBO,
        RegisterBO,
        LoginBO,
    }
    public SuperBO getBO(BO bo){
        switch(bo){
            case PATIENTBO:
                return new PatientBOImpl();
                case TheropyProgramme:
                    return new THeropyProgrammeBOImpl();
                    case PaymentBO:
                        return new PaymentBOImpl();
            case TherapistBO:
                return new TherapistBOImpl();
                case PatientProgrammeBO:
                    return new PatientProgrammeBOImpl();
                    case TheraphistSessionBO:
                        return new TheraphistSessionBOImpl();
            case RegisterBO:
                return new RegisterBOImpl();
                case LoginBO:
                    return new  LoginBOImpl();
        }
        return null;
    }
}
