package lk.orm_project01.bo.impl;

import lk.orm_project01.bo.custom.RegisterBO;
import lk.orm_project01.dao.DAOFactory;
import lk.orm_project01.dao.custom.RegisterDAO;
import lk.orm_project01.dto.RegisterDTO;
import lk.orm_project01.entity.Register;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.ArrayList;
import java.util.List;


public class RegisterBOImpl implements RegisterBO {

    private final RegisterDAO registerDAO= (RegisterDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.RegisterDAO);
    private final BCryptPasswordEncoder bCryptPasswordEncorder=new BCryptPasswordEncoder(12);
    @Override
    public boolean addUser(RegisterDTO registerDTO) throws Exception {
        registerDTO.setPassword(bCryptPasswordEncorder.encode(registerDTO.getPassword()));
       return registerDAO.save(new Register(registerDTO.getUserName(),registerDTO.getPassword(),registerDTO.getEmail(),registerDTO.getUserType()));
    }

    @Override
    public boolean updateUser(RegisterDTO registerDTO) throws Exception {
        registerDTO.setPassword(bCryptPasswordEncorder.encode(registerDTO.getPassword()));
        return registerDAO.update(new Register(registerDTO.getUserName(),registerDTO.getPassword(),registerDTO.getEmail(),registerDTO.getUserType()));
    }

    @Override
    public boolean deleteUser(RegisterDTO registerDTO) throws Exception {
       return registerDAO.delete(new Register(registerDTO.getUserName(),null,null,null));

    }

    @Override
    public RegisterDTO searchUser(String userName) throws Exception {
        lk.orm_project01.entity.Register register =registerDAO.find(new Register(userName,null,null,null));
        return new RegisterDTO(register.getUserName(),register.getPassword(),register.getEmail(),register.getUserType());
    }

    @Override
    public List<RegisterDTO> getAllUser() throws Exception {
        List<RegisterDTO> registerDTO=new ArrayList<>();
        for(Register register:registerDAO.getAll()){
            System.out.println(register.getUserType());
            registerDTO.add(new RegisterDTO(register.getUserName(),register.getPassword(),register.getEmail(),register.getUserType()));
        }

        return registerDTO;
    }

}
