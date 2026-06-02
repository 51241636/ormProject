package lk.orm_project01.bo.custom;

import lk.orm_project01.dto.LoginDTO;

public interface LoginBo extends SuperBO {
    boolean checkLoginDt(LoginDTO loginDTO)throws Exception;
}
