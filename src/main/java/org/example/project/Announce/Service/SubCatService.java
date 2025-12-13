package org.example.project.Announce.Service;


import lombok.RequiredArgsConstructor;
import org.example.project.Announce.entity.SubCategory;
import org.example.project.Announce.entity.Category;
import org.example.project.Announce.repository.SubCategoryRepository;
import org.example.project.Announce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubCatService {
    @Autowired
    private final SubCategoryRepository subRep;
    private final CategoryRepository catRep;

    public SubCategory AddSubCategory(SubCategory subCat, Integer categoryId) {
        Category cat = catRep.findById(categoryId)
                .orElseThrow(()-> new RuntimeException("category not found"));

        subCat.setCategory(cat);
        return subRep.save(subCat);
    }
    public SubCategory getById(Integer subCatId) {
        return subRep.findById(subCatId)
                .orElseThrow(()-> new RuntimeException("SubCategory not found"));
    }
    public List<SubCategory> findAll() {
        return subRep.findAll();
    }
    public SubCategory updateSubCategory(SubCategory subCatN, Integer subCatId) {
        SubCategory oldSubCat = getById(subCatId);
        oldSubCat.setSubName(subCatN.getSubName());
        return subRep.save(oldSubCat);
    }
    public void deleteSubCategory(Integer id) {
        subRep.deleteById(id);
    }
    public List<SubCategory> findBySubCategoryName(String subCategoryName) {
        return subRep.findBySubName(subCategoryName);
    }
    public List<SubCategory> findBySubCategoryId(Integer categoryId) {
        return subRep.findByCategory_CategoryId(categoryId);
    }

}
