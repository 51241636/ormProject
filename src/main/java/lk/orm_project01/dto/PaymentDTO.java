package lk.orm_project01.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class PaymentDTO
{
private int paymentId;
private int PaymentProgrammeId;
    private double amount;
    private LocalDate date;
    private String name;
    private String status;
    private String patientName;
}
