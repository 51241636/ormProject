package lk.orm_project01.TM;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class TherapySessionTM {
    private int  sessionId;
    private int patientProgrammeId;
    private String patientName;
    private String ProgrammeName;
    private String therapiestName;
    private LocalDate date;
    private String note;

}
