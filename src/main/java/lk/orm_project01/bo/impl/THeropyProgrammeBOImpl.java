package lk.orm_project01.bo.impl;

import lk.orm_project01.bo.custom.TheropyProgrammeBO;
import lk.orm_project01.dao.DAOFactory;
import lk.orm_project01.dao.custom.TheropyProgrammeDAO;
import lk.orm_project01.dto.TheropyProgrammeDTO;
import lk.orm_project01.entity.TheropyProgramme;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class THeropyProgrammeBOImpl implements TheropyProgrammeBO {
    TheropyProgrammeDAO theropyProgrammeDAO= (TheropyProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TheropyProgrammeDAO);
    @Override
    public List<TheropyProgrammeDTO> getAllTheropyProgramme() throws SQLException {
        List<TheropyProgrammeDTO> theropyProgrammeDTOS=new ArrayList<TheropyProgrammeDTO>();
        for(TheropyProgramme theropyProgramme :theropyProgrammeDAO.getAll() ){
            if(theropyProgramme.getActiveStatus().equalsIgnoreCase("active")){
                theropyProgrammeDTOS.add ( new TheropyProgrammeDTO(theropyProgramme.getTheropyProgrammeId(),theropyProgramme.getTheropyProgrammeName(),theropyProgramme.getTheropyProgrammeDuration(),theropyProgramme.getFee(),"Active"));
            }

        }

        return theropyProgrammeDTOS;
    }

    @Override
    public boolean addProgramme(TheropyProgrammeDTO dto) throws Exception {
        TheropyProgramme theropyProgramme = new TheropyProgramme();
        theropyProgramme.setTheropyProgrammeName(dto.getProgrammeName());
        theropyProgramme.setTheropyProgrammeDuration(dto.getDuration());
        theropyProgramme.setFee(dto.getFee());

        theropyProgramme.setActiveStatus("Active");
        return theropyProgrammeDAO.save(theropyProgramme);

    }

    @Override
    public boolean updateProgramme(TheropyProgrammeDTO dto) throws Exception {
        TheropyProgramme theropyProgramme = new TheropyProgramme();
        theropyProgramme.setTheropyProgrammeId(dto.getProgrammeId());
        theropyProgramme.setTheropyProgrammeName(dto.getProgrammeName());
        theropyProgramme.setTheropyProgrammeDuration(dto.getDuration());
        theropyProgramme.setFee(dto.getFee());
        theropyProgramme.setActiveStatus("Active");
        return theropyProgrammeDAO.update(theropyProgramme);

    }

    @Override
    public boolean deleteProgramme(TheropyProgrammeDTO dto) throws Exception {
        TheropyProgramme theropyProgramme = new TheropyProgramme();
        theropyProgramme.setTheropyProgrammeId(dto.getProgrammeId());
        theropyProgramme.setActiveStatus("DeActive");
        return theropyProgrammeDAO.delete(theropyProgramme);
    }

    @Override
    public TheropyProgrammeDTO searchProgramme(int id) throws Exception {
        TheropyProgramme theropyProgramme= new TheropyProgramme();
        theropyProgramme.setTheropyProgrammeId(id);
        lk.orm_project01.entity.TheropyProgramme theropyProgramme1 =theropyProgrammeDAO.find(theropyProgramme);
        return new TheropyProgrammeDTO(theropyProgramme1.getTheropyProgrammeId(), theropyProgramme1.getTheropyProgrammeName(),theropyProgramme1.getTheropyProgrammeDuration(),theropyProgramme1.getFee(),null);
    }
}
