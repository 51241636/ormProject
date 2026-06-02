package lk.orm_project01.bo.impl;

import lk.orm_project01.TM.TheraphistTM;
import lk.orm_project01.bo.custom.TherapistBO;
import lk.orm_project01.config.FactoryConfiguration;
import lk.orm_project01.dao.*;
import lk.orm_project01.dao.custom.TheraphistProhrammeDAO;
import lk.orm_project01.dao.custom.TherapistDAO;
import lk.orm_project01.dao.custom.TheropyProgrammeDAO;
import lk.orm_project01.dto.TheropistDTO;
import lk.orm_project01.dto.TheropyProgrammeDTO;
import lk.orm_project01.entity.Therapist;
import lk.orm_project01.entity.TherapistProgramme;
import lk.orm_project01.entity.TheropyProgramme;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TherapistBOImpl implements TherapistBO {
    TherapistDAO therapistDAO= (TherapistDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TherapistDAO);
    TheraphistProhrammeDAO theraphistProhrammeDAO= (TheraphistProhrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TherapistProgrammeDAO);
    TheropyProgrammeDAO theropyProgrammeDAO= (TheropyProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TheropyProgrammeDAO);
    private  final FactoryConfiguration factoryConfiguration=FactoryConfiguration.getFactoryConfiguration();
    @Override
    public boolean addTherapist(TheropistDTO dto) throws Exception {

            Therapist therapist=new Therapist();
            therapist.setTherapistName(dto.getTheropistName());
            therapist.setSpecialty(dto.getSpecialty());
            therapist.setContact(dto.getContact());
            therapist.setAvailability("Available");
            therapist.setStatus("Active");
        System.out.println(dto.getProgrammeId());
        TheropyProgramme theropyProgramme=theropyProgrammeDAO.find(new TheropyProgramme(dto.getProgrammeId(),null,null,null,null,null,null) );
            TherapistProgramme therapistProgramme=new TherapistProgramme();
            therapistProgramme.setTherapist(therapist);
            therapistProgramme.setTheropyProgramme(theropyProgramme);
            therapist.setTherapistProgrammes(List.of(therapistProgramme));
            theropyProgramme.setTheropistProgrammes(List.of(therapistProgramme));
            return therapistDAO.save(therapist);




//        return false;
    }

    @Override
    public boolean updateTherapist(TheropistDTO dto) throws Exception {

        Therapist therapist=new Therapist();
        therapist.setTherapistId(dto.getTheropistId());
        therapist.setTherapistName(dto.getTheropistName());
        therapist.setSpecialty(dto.getSpecialty());
        therapist.setContact(dto.getContact());
        therapist.setStatus("Active");
        therapist.setAvailability("available");
        TheropyProgramme newProgramme = theropyProgrammeDAO.find(new TheropyProgramme(dto.getProgrammeId(),null,null,null,null,null,null));
        if(newProgramme != null){
            theraphistProhrammeDAO.update(new TherapistProgramme(0,newProgramme,therapist));
            return therapistDAO.update(therapist);
        }else {
            return false;
        }

        //        TherapistProgramme therapistProgramme=new TherapistProgramme();
//
//        therapistProgramme.setTherapist(therapist);
//        therapistProgramme.setTheropyProgramme(newProgramme);
//        therapist.setTherapistProgrammes(List.of(therapistProgramme));


    }

    @Override
    public boolean deleteTherapist(TheropistDTO dto) throws Exception {


        Therapist therapist=new Therapist();
        therapist.setTherapistId(dto.getTheropistId());
        therapist.setTherapistName(dto.getTheropistName());
        therapist.setSpecialty(dto.getSpecialty());
        therapist.setContact(dto.getContact());
        therapist.setAvailability("available");
        therapist.setStatus("DeActive");
        return therapistDAO.delete(therapist);
    }

    @Override
    public List<TheraphistTM> getAllTherapist()throws SQLException {
        List<TheraphistTM> theropistTMS=new ArrayList<TheraphistTM>();
        for(Therapist therapist:therapistDAO.getAll()){
            if(therapist.getStatus().equalsIgnoreCase("Active")){
//                String therapistProgramme =theraphistProhrammeDAO.findProgramme(new TherapistProgramme(0,null,therapist));
                theropistTMS.add(new TheraphistTM(therapist.getTherapistId(),null,therapist.getTherapistName(),therapist.getSpecialty(),therapist.getContact()));
            }

        }
        return theropistTMS;
    }

    @Override
    public boolean deleteTheraphist(int therapiestId) throws SQLException {
        Therapist therapist=new Therapist();
        therapist.setTherapistId(therapiestId);
        return therapistDAO.delete(therapist);
    }

    @Override
    public TheropistDTO searchThraphist(int therapiestId) throws SQLException {
        Therapist therapist=new Therapist();
        therapist.setTherapistId(therapiestId);
        lk.orm_project01.entity.Therapist therapist1 =therapistDAO.find(therapist);
        if(therapist1==null){
            return null;
        }
        lk.orm_project01.entity.TheropyProgramme theropyProgramme =theraphistProhrammeDAO.findTherapyProgramme(therapist1.getTherapistId());
        if(theropyProgramme==null){
            return null;
        }else {
           lk.orm_project01.dto.TheropyProgrammeDTO theropyProgrammeDTO = new TheropyProgrammeDTO(theropyProgramme.getTheropyProgrammeId(), theropyProgramme.getTheropyProgrammeName(),theropyProgramme.getTheropyProgrammeDuration(),theropyProgramme.getFee(),"Active");
            TheropistDTO theropistDTO=new TheropistDTO();
            theropistDTO.setTheropistName(therapist1.getTherapistName());
            theropistDTO.setSpecialty(therapist1.getSpecialty());
            theropistDTO.setContact(therapist1.getContact());
            theropistDTO.setTheropyProgrammeDTO(theropyProgrammeDTO);
            return theropistDTO;
        }

    }

    @Override
    public List<TheropistDTO> getAllUniqueTherapist(int programmeId) throws SQLException {
        List<TheropistDTO> theropistDTOS=new ArrayList<>();
        java.util.List<TherapistProgramme> therapistProgrammes =theraphistProhrammeDAO.getAllUniqueTheraphist(programmeId);
        if(therapistProgrammes.size()>0){
            for (TherapistProgramme therapistProgramme:therapistProgrammes) {
                if(therapistProgramme.getTherapist().getStatus().equalsIgnoreCase("Active")){
                    theropistDTOS.add(new TheropistDTO(therapistProgramme.getTherapist().getTherapistId(),programmeId,therapistProgramme.getTherapist().getTherapistName(),therapistProgramme.getTherapist().getSpecialty(),therapistProgramme.getTherapist().getContact(),null));
                }


            }
            return theropistDTOS;
        }else {
            return null;
        }


    }
}
