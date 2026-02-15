package org.example.project.Announce.Controller;


import lombok.RequiredArgsConstructor;
import org.example.project.Announce.Service.AnnounceService;
import org.example.project.Announce.Service.CategoryService;
import org.example.project.Announce.Service.SubCatService;
import org.example.project.Announce.entity.Announce;
import org.example.project.Announce.entity.Category;
import org.example.project.Announce.entity.SubCategory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final SubCatService subCatService;
    private final AnnounceService announceService;


    @GetMapping("/category-subcategory/new")
    public String showForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("subCategory", new SubCategory());
        model.addAttribute("categories", categoryService.findAll());
        return "/Announce/AddCategorySubCat";
    }

    @PostMapping("/category/NewCat")
    public String saveCategory(@ModelAttribute Category category) {
        categoryService.AddCat(category);
        return "redirect:/admin/dashboard";

    }

    @PostMapping("/subCat/New")
    public String saveSubCategory(@ModelAttribute SubCategory subCategory,
                                  @RequestParam("category") Integer categoryId) {
        subCatService.AddSubCategory(subCategory, categoryId);
        return "redirect:/admin/dashboard";

    }
    @GetMapping("/ListAnn-Cat/{id}")
    public String showListCategory(@PathVariable Integer id,
                                   @RequestParam(required = false) Integer subId,
                                   @RequestParam(required = false) Double minPrice,
                                   @RequestParam(required = false) Double maxPrice,
                                   Model model)  {

        Category category = categoryService.getById(id) ;
        List<SubCategory> subCategories = subCatService.findByCategoryId(id);
        List<Announce> announces = announceService
                .filterAnnounces(id, subId, minPrice, maxPrice);

        model.addAttribute("category", category);
        model.addAttribute("subCategories", subCategories);
        model.addAttribute("announces", announces);
        model.addAttribute("selectedSub", subId);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);

        return "/Announce/ListAnn-Cat";
    }



    @GetMapping("/ListAnn-Cat/{id}/search")
    public String search(@RequestParam String keyword, Model model){
        List<Announce> announces = announceService.search(keyword);
        model.addAttribute("announces", announces);
        model.addAttribute("keyword", keyword);
        return "/Announce/ListAnn-Cat";
    }

    }

