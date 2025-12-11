package org.example.project.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import org.example.project.entity.enums.AuthProvider;
import org.example.project.entity.enums.UserRole;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    public Admin() {
        super();
    }


    @Override
    public UserRole getUserRole() {
        return UserRole.ADMIN;
    }
}
