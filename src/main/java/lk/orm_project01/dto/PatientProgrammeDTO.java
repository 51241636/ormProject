package lk.orm_project01.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class PatientProgrammeDTO {
    private int patientProgrammeId;
    private int programmeId;
    private String patientName;
    private String Programme;
}
