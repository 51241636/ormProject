package lk.orm_project01.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TheropyProgrammeDTO {
    private int programmeId;
    private String programmeName;
    private String duration;
    private double fee;
    private String activeStatus;

    public TheropyProgrammeDTO(String programmeName, String programmeDuration, double programmeFee) {
        this.programmeName = programmeName;
        this.duration = programmeDuration;
        this.fee = programmeFee;
    }
}
