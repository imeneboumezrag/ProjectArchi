package org.example.project.Announce.repository;

import org.example.project.Announce.entity.Announce;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnounceRepository extends JpaRepository<Announce,Integer> {
List<Announce> findBySubCategory_SubCategoryId(Integer subCategoryId);
List<Announce> findBySubCategory_Category_CategoryId(Integer categoryId);
List<Announce> findByWilaya(String wilaya);
List<Announce> findByStatus(String status);
List<Announce> findByTitleContaining (String keyword);
List<Announce> findAllByOrderByCreationDateDesc();
List<Announce> findByClientId(Long clientId);


}
