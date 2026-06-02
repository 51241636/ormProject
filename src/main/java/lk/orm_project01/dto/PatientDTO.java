package lk.orm_project01.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class PatientDTO {
    private int patientId;
    private String name;
    private String age;
    private String contact;
    private String medicalHistory;
    private int programmeId;
    private double downPayment;
    private String activeStatus;
    private TheropyProgrammeDTO theropyProgrammeDTO;


    public PatientDTO(String patientName, String age, String patientNumber, String medicalHis,int programmeId,double downPayment,String activeStatus) {
        this.name=patientName;
        this.age=age;
        this.contact=patientNumber;
        this.medicalHistory=medicalHis;
        this.programmeId=programmeId;
        this.downPayment=downPayment;
        this.activeStatus=activeStatus;
    }
}
