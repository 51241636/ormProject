package lk.orm_project01.TM;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TheraphistTM {
    private int theropistId;
    private String ProgrammeName;
    private String theropistName;
    private String specialty;
    private String contact;
}
