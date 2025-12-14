package org.example.project.User.entity;

import jakarta.persistence.*;
import org.example.project.Announce.entity.Announce;
import org.example.project.User.entity.enums.AuthProvider;
import org.example.project.User.entity.enums.UserRole;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("CLIENT")
public class Client extends User {

    @Column(length = 50)
    private String wilaya;
    @Transient
    private String confirmPassword;

    @Transient
    private boolean acceptTerms;
    @Column
    private Integer rating; // optional, can be null

    @Column(nullable = false)
    private Integer totalAnounces = 0;

    @Column(nullable = false)
    private Boolean emailVerified = false;

    @Column(nullable = false)
    private Boolean phoneVerified = false;
    @OneToMany(
            mappedBy = "client",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Announce> annonces= new ArrayList<>();
    // helper method to add annonce
    public void addAnnonce(Announce annonce) {
        annonces.add(annonce);
        annonce.setClient(this);
    }

    public void removeAnnonce(Announce annonce) {
        annonces.remove(annonce);
        annonce.setClient(null);
    }

    // Constructors
    public Client() {
        super();
    }

    public Client(Long id, String fullName, String userName, String email, String phoneNumber, String password,
                  AuthProvider authProvider, String providerId, Boolean enabled, Boolean locked, String profileImageUrl,
                  LocalDateTime createdAt, LocalDateTime updatedAt,
                  String wilaya, Integer rating, Integer totalAnounces,
                  Boolean emailVerified, Boolean phoneVerified) {
        super(id, fullName, userName, email, phoneNumber, password, authProvider, providerId,
                enabled, locked, profileImageUrl, createdAt, updatedAt);
        this.wilaya = wilaya;
        this.rating = rating;
        this.totalAnounces = totalAnounces != null ? totalAnounces : 0;
        this.emailVerified = emailVerified != null ? emailVerified : false;
        this.phoneVerified = phoneVerified != null ? phoneVerified : false;
    }
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Announce> announces;
    // Abstract method implementation
    @Override
    public UserRole getUserRole() {
        return UserRole.CLIENT;
    }

    // Getters and Setters
    public String getWilaya() {
        return wilaya;
    }

    public void setWilaya(String wilaya) {
        this.wilaya = wilaya;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Integer getTotalAnounces() {
        return totalAnounces;
    }

    public void setTotalAnounces(Integer totalAnounces) {
        this.totalAnounces = totalAnounces;
    }

    public Boolean getEmailVerified() {
        return emailVerified;
    }

    public void setEmailVerified(Boolean emailVerified) {
        this.emailVerified = emailVerified;
    }

    public Boolean getPhoneVerified() {
        return phoneVerified;
    }

    public void setPhoneVerified(Boolean phoneVerified) {
        this.phoneVerified = phoneVerified;
    }
    // ADD GETTERS AND SETTERS FOR TRANSIENT FIELDS
    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public boolean isAcceptTerms() {
        return acceptTerms;
    }

    public void setAcceptTerms(boolean acceptTerms) {
        this.acceptTerms = acceptTerms;
    }

}

