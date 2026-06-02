package lk.orm_project01.dto;

import lk.orm_project01.entity.Therapist;
import lk.orm_project01.entity.TheropyProgramme;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TheropistDTO {
    private int theropistId;
    private int programmeId;
    private String theropistName;
    private String specialty;
    private String contact;
    private TheropyProgrammeDTO theropyProgrammeDTO;


    public TheropistDTO(int theropistId, String theropistName, String specialty, String contact) {
        this.theropistId = theropistId;
        this.theropistName = theropistName;
        this.specialty = specialty;
        this.contact = contact;
    }
}
