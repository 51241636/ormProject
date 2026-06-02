package lk.orm_project01.bo.impl;

import lk.orm_project01.TM.TherapySessionTM;
import lk.orm_project01.bo.custom.TheraphistSessionBO;
import lk.orm_project01.dao.*;
import lk.orm_project01.dao.custom.PatientProgrammeDAO;
import lk.orm_project01.dao.custom.PaymentDAO;
import lk.orm_project01.dao.custom.TheraphistSessionDAO;
import lk.orm_project01.dao.custom.TherapistDAO;
import lk.orm_project01.dto.PatientProgrammeDTO;
import lk.orm_project01.dto.TheraphySessionDTO;
import lk.orm_project01.dto.TheropistDTO;
import lk.orm_project01.entity.PatientProgramme;
import lk.orm_project01.entity.Therapist;
import lk.orm_project01.entity.TheropySession;
import lk.orm_project01.exception.PaymentException;

import java.util.ArrayList;
import java.util.List;

public class TheraphistSessionBOImpl implements TheraphistSessionBO {
    TheraphistSessionDAO theraphistSessionDAO= (TheraphistSessionDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TheraphistSessionDAO);
    PaymentDAO paymentDAO= (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PaymentDAO);
    PatientProgrammeDAO patientProgrammeDAO= (PatientProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PatientProgrammeDAO);
    TherapistDAO therapistDAO= (TherapistDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TherapistDAO);
    @Override
    public boolean addSession(TheraphySessionDTO theraphySessionDTO)throws Exception {
        Therapist therapist=new Therapist();
        therapist.setTherapistId(theraphySessionDTO.getTherapistDTO().getTheropistId());
        therapist.setTherapistName(theraphySessionDTO.getTherapistDTO().getTheropistName());
        therapist.setSpecialty(theraphySessionDTO.getTherapistDTO().getSpecialty());
        therapist.setContact(theraphySessionDTO.getTherapistDTO().getContact());

        PatientProgramme patientProgramme=new PatientProgramme();
        patientProgramme.setPatientProgrammeId(theraphySessionDTO.getPatientProgrammeDTO().getPatientProgrammeId());
        patientProgramme.setSessionBook(true);
        System.out.println(theraphySessionDTO.getPaymentBalance());
        boolean result=paymentDAO.updatePayment(theraphySessionDTO.getPatientProgrammeDTO().getPatientProgrammeId(),theraphySessionDTO.getPaymentBalance());
        if(result){
            TheropySession theropySession=new TheropySession();
            theropySession.setTherapist(therapist);
            theropySession.setPatientProgramme(patientProgramme);
            theropySession.setNote(theraphySessionDTO.getNote());
            theropySession.setDate(theraphySessionDTO.getDate());
            theraphistSessionDAO.save(theropySession);
            return patientProgrammeDAO.updateSessionBook(theraphySessionDTO.getPatientProgrammeDTO().getPatientProgrammeId());
        }else {
            throw new PaymentException("payment is not updated");
        }

    }

    @Override
    public boolean updateSession(TheraphySessionDTO theraphySessionDTO,int OldPatientProgrammeId) throws Exception {
        Therapist therapist=new Therapist();
        therapist.setTherapistId(theraphySessionDTO.getTherapistDTO().getTheropistId());
        therapist.setTherapistName(theraphySessionDTO.getTherapistDTO().getTheropistName());
        therapist.setSpecialty(theraphySessionDTO.getTherapistDTO().getSpecialty());
        therapist.setContact(theraphySessionDTO.getTherapistDTO().getContact());

        PatientProgramme patientProgramme=new PatientProgramme();
        patientProgramme.setPatientProgrammeId(theraphySessionDTO.getPatientProgrammeDTO().getPatientProgrammeId());
        patientProgramme.setSessionBook(true);

//        Therapist therapist=new Therapist(theraphySessionDTO.getTherapistDTO().getTheropistId(),theraphySessionDTO.getTherapistDTO().getTheropistName(),theraphySessionDTO.getTherapistDTO().getSpecialty(),theraphySessionDTO.getTherapistDTO().getContact(),null,null);
//        therapist.
        boolean result=paymentDAO.updatePayment(theraphySessionDTO.getPatientProgrammeDTO().getPatientProgrammeId(),theraphySessionDTO.getPaymentBalance());
        if(result){
            TheropySession theropySession=new TheropySession();
            theropySession.setTheropySessionId(theraphySessionDTO.getTheraphySessionId());
            theropySession.setTherapist(therapist);
            theropySession.setPatientProgramme(patientProgramme);
            patientProgramme.setTheropySessions(List.of(theropySession));
            therapist.setTheropySessions(List.of(theropySession));
            theropySession.setNote(theraphySessionDTO.getNote());
            theropySession.setDate(theraphySessionDTO.getDate());
            boolean result1=theraphistSessionDAO.update(theropySession);
            if(result1){
                boolean result2=patientProgrammeDAO.updateOldSessionBook(OldPatientProgrammeId);
                if(result2){
                    return patientProgrammeDAO.updateSessionBook(theraphySessionDTO.getPatientProgrammeDTO().getPatientProgrammeId());
                }else {
                    return false;
                }
            }else {
                return false;
            }

        }else {
            return false;
        }
    }

    @Override
    public TheraphySessionDTO searchSession(int id) throws Exception {
        lk.orm_project01.entity.TheropySession theropySession =theraphistSessionDAO.find(new TheropySession(id,null,null,null,null));
        if(theropySession!=null){
            lk.orm_project01.entity.PatientProgramme patientProgramme =patientProgrammeDAO.find(new PatientProgramme(theropySession.getPatientProgramme().getPatientProgrammeId(),null,null,null,null,false));
            lk.orm_project01.entity.Therapist therapist =therapistDAO.find(new Therapist(theropySession.getTherapist().getTherapistId(),null,null,null,null,null,null,null));
            lk.orm_project01.dto.PatientProgrammeDTO patientProgrammeDTO =new PatientProgrammeDTO(patientProgramme.getPatientProgrammeId(),patientProgramme.getTheropyProgramme().getTheropyProgrammeId(),patientProgramme.getPatient().getName(),patientProgramme.getTheropyProgramme().getTheropyProgrammeName());
            TheropistDTO theropistDTO=new TheropistDTO(therapist.getTherapistId(),therapist.getTherapistName(),therapist.getSpecialty(),therapist.getContact());
             return new TheraphySessionDTO(id,patientProgrammeDTO,theropistDTO,theropySession.getDate(),theropySession.getNote(),patientProgramme.getTheropyProgramme().getFee());
        }else {
            return null;
        }
    }

    @Override
    public void deleteSessions() throws Exception {
        theraphistSessionDAO.deleteExpiredSessions();
    }

    @Override
    public List<TherapySessionTM> getAll() throws Exception {
//        List<TheropySession> theropySession =theraphistSessionDAO.getAll();
        List<TherapySessionTM> therapySessionTMS=new ArrayList<>();
       for (TheropySession therpySession:theraphistSessionDAO.getAll()){
           TherapySessionTM therapySessionTM=new TherapySessionTM();
           therapySessionTM.setSessionId(therpySession.getTheropySessionId());
           lk.orm_project01.entity.PatientProgramme patientProgramme =patientProgrammeDAO.find(new PatientProgramme(therpySession.getPatientProgramme().getPatientProgrammeId(),null,null,null,null,false));
           therapySessionTM.setPatientProgrammeId(patientProgramme.getPatientProgrammeId());
           therapySessionTM.setPatientName(patientProgramme.getPatient().getName());
           therapySessionTM.setProgrammeName(patientProgramme.getTheropyProgramme().getTheropyProgrammeName());
           therapySessionTM.setTherapiestName(therpySession.getTherapist().getTherapistName());
           therapySessionTM.setDate(therpySession.getDate());
           therapySessionTM.setNote(therpySession.getNote());
           therapySessionTMS.add(therapySessionTM);
        }
       return therapySessionTMS;
    }
}
