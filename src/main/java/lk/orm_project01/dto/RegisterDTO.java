package lk.orm_project01.dto;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class RegisterDTO {
    private String userName;
    private String password;
    private String email;
    private String userType;
}
