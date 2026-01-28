package org.example.project.User.controller;

import org.example.project.Announce.Service.AnnounceService;
import org.example.project.Announce.Service.CategoryService;
import org.example.project.Announce.entity.Announce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class homepageController {
    @Autowired
    private AnnounceService announceService;
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/homepage")
    public String home(Model model) {
        List<Announce> recentAnnounces = announceService.getLatest();
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("announces", recentAnnounces);

        return "Auth/homepage";
    }
}
