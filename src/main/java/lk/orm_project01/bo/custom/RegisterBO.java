package lk.orm_project01.bo.custom;

import lk.orm_project01.dto.RegisterDTO;

import java.util.List;

public interface RegisterBO extends SuperBO {

    boolean addUser(RegisterDTO registerDTO) throws Exception;
    boolean updateUser(RegisterDTO registerDTO) throws Exception;
    boolean deleteUser(RegisterDTO registerDTO) throws Exception;
     RegisterDTO searchUser(String userName) throws Exception;
    List<RegisterDTO> getAllUser() throws Exception;
}
