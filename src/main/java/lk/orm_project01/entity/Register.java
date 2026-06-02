package lk.orm_project01.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;


@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "register-cache"
)
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Getter
@Setter
@ToString
@Entity
@Table(name = "register")
public class Register {
    @Id
    @Column(length = 50)
    private String userName;
    private String password;
    private String email;
    private String userType;
}
