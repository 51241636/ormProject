package lk.orm_project01.dto;

import lk.orm_project01.entity.Therapist;
import lombok.*;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TheraphySessionDTO {
    private int theraphySessionId;
    private PatientProgrammeDTO patientProgrammeDTO;
    private TheropistDTO therapistDTO;
    private LocalDate date;
    private String note;
    private Double paymentBalance;

    public TheraphySessionDTO(PatientProgrammeDTO patientProgrammeDTO, TheropistDTO theropistDTO, LocalDate date, String note,double paymentBalance) {
        this.patientProgrammeDTO = patientProgrammeDTO;
        this.therapistDTO = theropistDTO;
        this.date = date;
        this.note = note;
        this.paymentBalance = paymentBalance;
    }
}
