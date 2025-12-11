package org.example.project.repository;

import org.example.project.entity.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategory,Integer> {
    List<SubCategory> findBySubName(String subCategoryName);
    List<SubCategory> findByCategory_CategoryId(Integer categoryId);
}
