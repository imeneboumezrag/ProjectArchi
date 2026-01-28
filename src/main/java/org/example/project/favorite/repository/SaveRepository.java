package org.example.project.favorite.repository;

import org.example.project.favorite.entity.Save_Announce;
import org.example.project.User.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SaveRepository extends JpaRepository<Save_Announce, Integer> {
    boolean existsByUserIdAndAnnounceId(Long userId, Integer announceId);

    Optional<Save_Announce> findByUserIdAndAnnounceId(Long userId, Integer announceId);
    List<Save_Announce> findByUser(User user);
}
