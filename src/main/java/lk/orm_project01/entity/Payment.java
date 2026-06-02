package lk.orm_project01.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.sql.Date;
import java.time.LocalDate;

@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "payment-cache"
)
@AllArgsConstructor
@NoArgsConstructor

@Getter
@Setter
@ToString
@Entity
@Table(name = "payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int paymentId;
    private double amount;
    private LocalDate date;
    private String name;
    private String status;
    @ManyToOne
    @JoinColumn(name = "PatientProgrammeId")
    private PatientProgramme patientProgramme;


    public Payment(double amount, PatientProgramme patientProgramme) {
        this.amount = amount;
        this.patientProgramme = patientProgramme;
    }
}
