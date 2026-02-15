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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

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
    @PostMapping("/users/delete")
    public String deleteUser(@RequestParam("id") Long userId, RedirectAttributes redirectAttributes) {
        try {
            userRepository.deleteById(userId);
            redirectAttributes.addFlashAttribute("success", "User deleted successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete user.");
        }
        return "redirect:/admin/dashboard";
    }
    @PostMapping("/announces/delete")
    public String deleteAnnounce(@RequestParam("id") Long announceId, RedirectAttributes redirectAttributes) {
        try {
            announceService.deleteById(announceId); // assuming you have this method in your service
            redirectAttributes.addFlashAttribute("success", "Announce deleted successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete announce.");
        }
        return "redirect:/admin/dashboard";
    }
    @GetMapping("/profile")
    public String showAdminProfile(Model model, Principal principal){
        String email = principal.getName();
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if(optionalUser.isPresent()) {
            User user = optionalUser.get();
            String memberSince = user.getCreatedAt().format(DateTimeFormatter.ofPattern("MMMM yyyy"));
            model.addAttribute("memberSince", memberSince);
            model.addAttribute("user", user); // <-- use "user" everywhere
        }

        return "Auth/adminProfil"; // HTML uses "user" not "admin"
    }



}




