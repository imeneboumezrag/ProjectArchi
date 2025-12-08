package org.example.project.entity;

import ch.qos.logback.core.joran.spi.NoAutoStart;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;
import org.example.project.entity.enums.AuthProvider;
import org.example.project.entity.enums.UserRole;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;


@Entity
@Table(name="users",
indexes = {
        @Index(name="idx_email", columnList = "email", unique=true),
        @Index(name="idx_phone", columnList="phoneNumber"),
        @Index(name="idx_username", columnList = "userName", unique = true)
})
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="user_type", discriminatorType = DiscriminatorType.STRING)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 10, max = 100, message = "names must be between 10 and 100")
    @Column(length = 100, nullable = true)
    private String fullName;
    @NotBlank(message = "username is obligatory")
    @Size(min = 2, max = 80, message = "username must be between 2 and 80")
    @Column(nullable = false, length = 80)
    private String userName;
    @NotBlank(message = "email is obligatory")
    @Size(min = 2, max = 80, message = "email must be between 2 and 80")
    @Column(nullable = false, length = 80)
    private String email;
    @Column(length = 20, nullable = false)
    private String phoneNumber;
    @Column(length = 255)
    private String password;
    @Column(length = 255)
    private String profileImageUrl;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AuthProvider authProvider = AuthProvider.LOCAL;
    @Column(length = 100)
    private String providerId; // OAuth provider ID (Google ID, etc.)

    @Column(nullable = false)
    private Boolean enabled = true;

    @Column(nullable = false)
    private Boolean locked = false;
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public abstract UserRole getUserRole();

    //Checks if the user logged in with Google OAuth (or any future OAuth).Returns true for Google, false for normal signup.Helps you skip password checks for OAuth users
    public boolean isAuthUser() {
        return authProvider != AuthProvider.LOCAL;
    }
}





