package lk.orm_project01.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "therapistProgramme-cache"
)
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@ToString
@Entity
@Table(name = "therapistProgramme")
public class TherapistProgramme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int therapistProgrammeId;
    @ManyToOne
    @JoinColumn(name = "theropyProgramme_id")
    private TheropyProgramme theropyProgramme;
    @ManyToOne
    @JoinColumn(name = "therapist_id")
    private Therapist therapist;
}
