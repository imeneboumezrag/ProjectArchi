package org.example.project.Announce.Controller;


import lombok.RequiredArgsConstructor;
import org.example.project.Announce.Service.CategoryService;
import org.example.project.Announce.Service.SubCatService;
import org.example.project.Announce.entity.Category;
import org.example.project.Announce.entity.SubCategory;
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

    @GetMapping("/admin/category-subcategory/new")
    public String showForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("subCategory", new SubCategory());
        model.addAttribute("categories", categoryService.findAll());
        return "/Announce/AddCategorySubCat";
    }

    @PostMapping("/category/NewCat")
    public String saveCategory(@ModelAttribute Category category) {
        categoryService.AddCat(category);
        return "redirect:/dashbord";//
    }

    @PostMapping("/subCat/New")
    public String saveSubCategory(@ModelAttribute SubCategory subCategory,
                                  @RequestParam("category") Integer categoryId) {
        subCatService.AddSubCategory(subCategory, categoryId);
        return "redirect:/dashbord";
    }
    }

