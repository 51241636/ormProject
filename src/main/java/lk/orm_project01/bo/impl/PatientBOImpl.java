package lk.orm_project01.bo.impl;

import lk.orm_project01.bo.custom.PatientBO;
import lk.orm_project01.dao.DAOFactory;
import lk.orm_project01.dao.custom.PatientDAO;
import lk.orm_project01.dao.custom.PatientProgrammeDAO;
import lk.orm_project01.dao.custom.TheropyProgrammeDAO;
import lk.orm_project01.dto.PatientDTO;
import lk.orm_project01.dto.TheropyProgrammeDTO;
import lk.orm_project01.entity.Patient;
import lk.orm_project01.entity.PatientProgramme;
import lk.orm_project01.entity.Payment;
import lk.orm_project01.entity.TheropyProgramme;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientBOImpl implements PatientBO {
    PatientDAO patientDAO= (PatientDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PATIENT);
    TheropyProgrammeDAO theropyProgrammeDAO= (TheropyProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TheropyProgrammeDAO);
    PatientProgrammeDAO patientProgrammeDAO= (PatientProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PatientProgrammeDAO);

//    Add Patient and his downpayment
    @Override
    public boolean addPatient(PatientDTO dto) throws Exception {


           lk.orm_project01.entity.Patient patient =new Patient();
           patient.setName(dto.getName());
           patient.setAge(dto.getAge());
           patient.setContact(dto.getContact());
           patient.setMedicalHistory(dto.getMedicalHistory());
           patient.setActiveStatus(dto.getActiveStatus());
        TheropyProgramme theropyProgramme=theropyProgrammeDAO.find(new TheropyProgramme(dto.getProgrammeId(),null,null,null,null,null,null) );

           PatientProgramme p=new PatientProgramme();
           p.setPatient(patient);
           p.setTheropyProgramme(theropyProgramme);

           Payment payment=new Payment();
           payment.setAmount(dto.getDownPayment());
           payment.setDate(LocalDate.now());
            lk.orm_project01.entity.TheropyProgramme theropyProgramme1 =theropyProgrammeDAO.find(new TheropyProgramme(dto.getProgrammeId(),null,null,null,null,null,null));
            if(theropyProgramme1.getFee() ==dto.getDownPayment()){
                payment.setStatus("Completed");
            }else {
                payment.setStatus("pending");
            }

           payment.setPatientProgramme(p);
           p.setPayments(List.of(payment));
           patient.setPatientProgrammes(List.of(p));
           return patientDAO.save(patient);

    }

    @Override
    public boolean updatePatient(PatientDTO dto) throws Exception {

        lk.orm_project01.entity.Patient patient =new Patient();
        patient.setId(dto.getPatientId());
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setContact(dto.getContact());
        patient.setMedicalHistory(dto.getMedicalHistory());
        patient.setActiveStatus(dto.getActiveStatus());
        return patientDAO.update(patient);
    }

    @Override
    public boolean deletePatient(PatientDTO dto) throws Exception {
        lk.orm_project01.entity.Patient patient =new Patient();
        patient.setId(dto.getPatientId());
        patient.setActiveStatus("DeActive");
        return patientDAO.delete(patient);


    }

    @Override
    public PatientDTO searchPatient(int patientId) throws Exception {

        lk.orm_project01.entity.Patient patient =patientDAO.find(new Patient(patientId,null,null,null,null,null,null));

        PatientDTO dto=new PatientDTO();
        dto.setPatientId(patient.getId());
        dto.setName(patient.getName());
        dto.setAge(patient.getAge());
        dto.setContact(patient.getContact());
        dto.setMedicalHistory(patient.getMedicalHistory());
        dto.setActiveStatus(patient.getActiveStatus());
        lk.orm_project01.entity.TheropyProgramme theropyProgramme =patientProgrammeDAO.findTherapyProgramme(patient.getId());
        lk.orm_project01.dto.TheropyProgrammeDTO theropyProgrammeDTO = new TheropyProgrammeDTO(theropyProgramme.getTheropyProgrammeId(), theropyProgramme.getTheropyProgrammeName(),theropyProgramme.getTheropyProgrammeDuration(),theropyProgramme.getFee(),"Active");
        dto.setTheropyProgrammeDTO(theropyProgrammeDTO);
//        System.out.println(patient.getPatientProgrammes());
//        patientProgrammeDAO.getDownPayment()
//        System.out.println(patient.getPatientProgrammes().get(patient.getPatientProgrammes().size()-1));


//        if(!patient.getPatientProgrammes().isEmpty() ){
//            PatientProgramme patientProgramme=patient.getPatientProgrammes().get(patient.getPatientProgrammes().size()-1);
//            if(patientProgramme!=null){
//                lk.orm_project01.entity.Payment downPayment =patientProgramme.getPayments().get(0);
//                dto.setDownPayment(downPayment.getAmount());
//            }
//        }

        return dto;
    }

    @Override
    public List<PatientDTO> getAllPatient() throws Exception {
        List<PatientDTO> patientDTOList=new ArrayList<>();
        for(Patient patient:patientDAO.getAll()){
            if(patient.getActiveStatus().equalsIgnoreCase("Active")){
                patientDTOList.add(new PatientDTO(patient.getId(),patient.getName(),patient.getAge(),patient.getContact(),patient.getMedicalHistory(),0,0,null,null));
            }

        }
        return patientDTOList;
    }
}
