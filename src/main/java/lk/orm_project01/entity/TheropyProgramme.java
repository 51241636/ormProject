package lk.orm_project01.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.util.List;
@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "TheropyProgramme-cache"
)
@AllArgsConstructor
@NoArgsConstructor

@Getter
@Setter
@ToString
@Entity
@Table(name = "theropyProgramme")
public class TheropyProgramme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int theropyProgrammeId;
 private String theropyProgrammeName;
 private String theropyProgrammeDuration;
 private Double fee;
 private String activeStatus;
    @OneToMany(mappedBy = "theropyProgramme", cascade = CascadeType.ALL)
    private List<PatientProgramme> patientProgrammes;
    @OneToMany(mappedBy = "theropyProgramme",cascade = CascadeType.ALL)
    private List<TherapistProgramme> theropistProgrammes;
}
