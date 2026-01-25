package org.example.project.User.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.project.Announce.Service.AnnounceService;
import org.example.project.Announce.entity.Announce;
import org.example.project.User.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.project.Announce.entity.Announce;
import org.example.project.User.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminController {
    private final UserRepository userRepository;
    private final AnnounceService announceService;

    /**
     * Admin dashboard
     */
    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {

        List<Announce> announces = announceService.getALL();
        List<User> users = userRepository.findAll(); // directly from repository

        model.addAttribute("announces", announces);
        model.addAttribute("users", users);

        return "Auth/dashboard";
    }
}




