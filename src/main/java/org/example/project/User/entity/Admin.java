package org.example.project.User.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import org.example.project.User.entity.enums.UserRole;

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
