package org.example.project.Announce.repository;

import org.example.project.Announce.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImageRepository extends JpaRepository<Image,Integer> {
    List<Image> findByAnnounce_Id(Integer announceId);
}
