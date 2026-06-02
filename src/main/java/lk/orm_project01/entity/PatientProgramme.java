package lk.orm_project01.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.util.List;

@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "patientProgramme-cache"
)
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@ToString
@Entity
@Table(name = "PatientProgramme")
public class PatientProgramme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int PatientProgrammeId;
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
    @ManyToOne
    @JoinColumn(name = "theropyProgrammeId")
    private TheropyProgramme theropyProgramme;
    @OneToMany(mappedBy = "patientProgramme", cascade = CascadeType.ALL)
    private List<Payment> payments;
    @OneToMany(mappedBy = "patientProgramme", cascade = CascadeType.ALL)
    private List<TheropySession> theropySessions;
    private boolean sessionBook;

}
