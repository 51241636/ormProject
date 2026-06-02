package lk.orm_project01.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.util.List;

@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "therapist-cache"
)
@AllArgsConstructor
@NoArgsConstructor

@Getter
@Setter
@ToString
@Entity
@Table(name = "therapist")
public class Therapist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int therapistId;
    private String therapistName;
    private String specialty;
    private String contact;
    private String availability;
    private String status;
    @OneToMany(mappedBy = "therapist", cascade = CascadeType.ALL)
    private List<TherapistProgramme> therapistProgrammes;
    @OneToMany(mappedBy = "therapist", cascade = CascadeType.ALL)
    private List<TheropySession> theropySessions;

}
