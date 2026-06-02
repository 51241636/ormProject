package lk.orm_project01.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.time.LocalDate;

@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "theropySession-cache"
)
@AllArgsConstructor
@NoArgsConstructor

@Getter
@Setter
@ToString
@Entity
@Table(name = "theraphySession")
public class TheropySession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int theropySessionId;
    @ManyToOne
    @JoinColumn(name = "patientProgrammeId")
    private PatientProgramme patientProgramme;
    @ManyToOne
    @JoinColumn(name = "theropistId")
    private Therapist therapist;
    private String note;
    private LocalDate date;
}
