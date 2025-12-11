package org.example.project.Controller;


import lombok.RequiredArgsConstructor;
import org.example.project.Service.CategoryService;
import org.example.project.Service.SubCatService;
import org.example.project.entity.Category;
import org.example.project.entity.SubCategory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final SubCatService subCatService;

    @GetMapping("/category/new")
    public String showcategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "AddCategorySubCat";
    }
    @PostMapping("/category/NewCat")
    public String saveCategory(@ModelAttribute Category category) {
        categoryService.AddCat(category);
        return "redirect:/home";//
    }
    @GetMapping("/subcategory/new")
    public String showSubCategoryForm(Model model) {
        model.addAttribute("subCategory", new SubCategory());
        model.addAttribute("categories", categoryService.findAll());
        return "AddCategorySubCat";
    }

    @PostMapping("/subCat/New")
    public String saveSubCategory(@ModelAttribute SubCategory subCategory,
                                  @RequestParam("category") Integer categoryId) {
        subCatService.AddSubCategory(subCategory, categoryId);
        return "redirect:/home";
    }
    }

