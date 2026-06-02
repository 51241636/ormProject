package lk.orm_project01.bo.impl;

import lk.orm_project01.bo.custom.PatientProgrammeBO;
import lk.orm_project01.dao.DAOFactory;
import lk.orm_project01.dao.custom.PatientProgrammeDAO;
import lk.orm_project01.dao.custom.PaymentDAO;
import lk.orm_project01.dto.PatientProgrammeDTO;
import lk.orm_project01.entity.PatientProgramme;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientProgrammeBOImpl implements PatientProgrammeBO {
    PatientProgrammeDAO patientProgrammeDAO= (PatientProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PatientProgrammeDAO);
    PaymentDAO paymentDAO= (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PaymentDAO);
    @Override
    public List<PatientProgrammeDTO> getAllPatientProgramme()throws SQLException {


        List<PatientProgrammeDTO> patientProgrammeDTO=new ArrayList<>();
        for(PatientProgramme patientProgramme:patientProgrammeDAO.getAll()){
            if(patientProgramme.isSessionBook()==false){
                patientProgrammeDTO.add(new  PatientProgrammeDTO(patientProgramme.getPatientProgrammeId(),patientProgramme.getTheropyProgramme().getTheropyProgrammeId(),patientProgramme.getPatient().getName(),patientProgramme.getTheropyProgramme().getTheropyProgrammeName()));
            }

        }
        return patientProgrammeDTO;
    }

    @Override
    public double getAvailableBalance(int patientProgrammeId,int programmeId) throws SQLException {
        double fee=patientProgrammeDAO.searchFee(patientProgrammeId);
        double downPayment=paymentDAO.getDownPayment(patientProgrammeId);
        if(fee>downPayment){
            return fee-downPayment;
        }

        return 0;
    }
}
