package org.example.project.Announce.Service;

import lombok.RequiredArgsConstructor;
import org.example.project.Announce.entity.Category;
import org.example.project.Announce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    @Autowired
    private final CategoryRepository catRep;
    public Category AddCat(Category cat) {
        return catRep.save(cat);
    }
    public Category getById(Integer id) {
        return catRep.findById(id)
                .orElseThrow(()->new RuntimeException("Category not found"));

    }
    public List<Category> findAll(){
        return catRep.findAll();
    }
    public Category getByName(String name){
        return catRep.findByCategoryName(name)
                .orElseThrow(()->new RuntimeException("Category not found"));
    }
    public Category updateCategory(Integer id, Category cat) {
        Category updateCat = getById(id);
        updateCat.setCategoryName(cat.getCategoryName());
        return catRep.save(updateCat);
    }
    public void deleteCategory(Integer id) {
        catRep.deleteById(id);
    }
}