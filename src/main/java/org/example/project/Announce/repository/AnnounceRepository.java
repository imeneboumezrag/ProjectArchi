package org.example.project.Announce.repository;

import org.example.project.Announce.entity.Announce;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
    @Query("""

            SELECT a FROM Announce a 
            WHERE
        a.subCategory.category.categoryId = :categoryId
               AND (:subId IS NULL OR a.subCategory.subCategoryId = :subId)
               AND (:minPrice IS NULL OR a.price >= :minPrice)
               AND (:maxPrice IS NULL OR a.price <= :maxPrice)
               """)
    List<Announce> filterAnnounces(
            @Param("categoryId") Integer categoryId,
            @Param("subId") Integer subId,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice);
    @Query("SELECT a FROM Announce a WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Announce> searchByTitle(@Param("keyword") String keyword);


}
