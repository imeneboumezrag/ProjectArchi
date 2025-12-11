package org.example.project.repository;

import org.example.project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUserName(String userName);
    Boolean existsByEmail(String email);
    Boolean existsByPhoneNumber(String phoneNumber);
    Boolean existsByUserName(String userName);
    @Query("SELECT COUNT(u) FROM User u WHERE TYPE(u) = Client")
    Long countClients();

    @Query("SELECT COUNT(u) FROM User u WHERE TYPE(u) = Admin")
    Long countAdmins();
}
