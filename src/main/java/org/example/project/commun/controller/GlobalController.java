package org.example.project.commun.controller;

import org.example.project.Announce.Service.AnnounceService;
import org.example.project.User.repository.ClientRepository;
import org.example.project.favorite.Service.SaveService;
import org.example.project.Announce.entity.Announce;
import org.example.project.User.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.example.project.Announce.Service.CategoryService;
import org.example.project.Announce.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class GlobalController {
    @Autowired
    private final CategoryService categoryService;
    @Autowired
    private SaveService saveService;


    public GlobalController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @ModelAttribute("categories")
    public List<Category> getAllCategories() {
        return categoryService.findAll();  }

    @ModelAttribute("favorites")
    public List<Announce> favorites(@AuthenticationPrincipal CustomUserDetails userDetails) {

        if (userDetails == null) {
            return new ArrayList<>();
        }

        return saveService.getUserFavorites(userDetails.getUser());
    }

    @ModelAttribute("principalId")
    public Long principalId(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return userDetails != null ? userDetails.getUserId() : null;
    }

}
