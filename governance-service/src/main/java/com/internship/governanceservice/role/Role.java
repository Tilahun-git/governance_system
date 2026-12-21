package com.internship.governanceservice.role;

import com.internship.governanceservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "roles")
@SuperBuilder
@EntityListeners(AuditingEntityListener.class)

public class Role extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

}
