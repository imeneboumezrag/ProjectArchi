package org.example.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.example.project.entity.enums.UserRole;

@Entity
@DiscriminatorValue("CLIENT")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
public class Client extends User {
    @Column(length = 50)
    private String wilaya;

    @Column
    private Integer rating; // optional, can be null

    @Column(nullable = false)
    private Integer totalAnounce = 0;

    @Column(nullable = false)
    private Boolean emailVerified = false;

    @Column(nullable = false)
    private Boolean phoneVerified = false;

    @Override
    public UserRole getUserRole() {
        return UserRole.CLIENT;
    }
}
