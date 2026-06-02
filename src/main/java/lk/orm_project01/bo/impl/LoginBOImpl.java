package lk.orm_project01.bo.impl;

import lk.orm_project01.bo.custom.LoginBo;
import lk.orm_project01.dao.DAOFactory;
import lk.orm_project01.dao.custom.RegisterDAO;
import lk.orm_project01.dto.LoginDTO;
import lk.orm_project01.dto.RegisterDTO;
import lk.orm_project01.entity.Register;
import org.mindrot.jbcrypt.BCrypt;

public class LoginBOImpl implements LoginBo {
    private final RegisterDAO registerDAO= (RegisterDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.RegisterDAO);
    public static String userType;

    @Override
    public boolean checkLoginDt(LoginDTO loginDTO)throws Exception {
        Register reg=registerDAO.find(new Register(loginDTO.getUsername(),null,null,null));

        if(reg!=null){
            System.out.println(reg.getUserName());
            RegisterDTO registerDTO=new RegisterDTO(reg.getUserName(),reg.getPassword(),reg.getEmail(),reg.getUserType());

            if(BCrypt.checkpw(loginDTO.getPassword().trim(),reg.getPassword())){
                userType=reg.getUserType();
                return true;
            }else {
                System.out.println("password wrong");
                return false;
            }
        }else {
            return  false;
        }
    }
}
