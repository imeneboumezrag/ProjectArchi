package org.example.project.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.project.entity.Admin;
import org.example.project.entity.Client;
import org.example.project.security.CustomUserDetails;
import org.example.project.service.AuthentificationService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthentificationService authenticationService;

    // Home redirect
    @GetMapping("/")
    public String home() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() &&
                !"anonymousUser".equals(auth.getPrincipal())) {
            return "redirect:/homepage";
        }
        return "redirect:/homepage";
    }

    // Login page
    @GetMapping("/login")
    public String showLoginPage(@RequestParam(required = false) String error,
                                @RequestParam(required = false) String logout,
                                Model model) {
        if (error != null) {
            model.addAttribute("errorMessage", "Email ou mot de passe incorrect");
        }
        if (logout != null) {
            model.addAttribute("successMessage", "Vous avez été déconnecté");
        }
        model.addAttribute("client", new Client()); // just for form binding
        return "Auth/login";
    }

    // Signup page
    @GetMapping("/signup")
    public String showSignupPage(Model model) {
        model.addAttribute("client", new Client());
        return "Auth/signup";
    }

    // Signup POST
    @PostMapping("/auth/signup")
    public String processSignup(@Valid @ModelAttribute("client") Client client,
                                @RequestParam("confirmPassword") String confirmPassword,
                                BindingResult bindingResult,
                                Model model,
                                RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "Auth/signup";
        }

        String result = authenticationService.registerClient(client, confirmPassword);

        if (!"SUCCESS".equals(result)) {
            model.addAttribute("errorMessage", result);
            return "Auth/signup";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Inscription réussie ! Vous pouvez vous connecter.");
        return "redirect:/login";
    }
    @GetMapping("/signupAdmin")
    public String showSignupAdminPage(Model model){
        model.addAttribute("admin", new Admin());
        return "Auth/signupAdmin";
    }
    @GetMapping("/homepage")
        public String showHomepage(){
        return "Auth/homepage";
        }
    @PostMapping("/auth/signupAdmin")
    public String processAdminSignup(
            @Valid @ModelAttribute("admin") Admin admin,
            @RequestParam("confirmPassword") String confirmPassword,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ){
        if (bindingResult.hasErrors()){
            return "Auth/signupAdmin";
        }
        String result = authenticationService.registerAdmin(admin,confirmPassword);
        if (!"SUCCESS".equals(result)) {
            model.addAttribute("errorMessage", result);
            return "Auth/admin-signup";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Admin registered! You can now log in.");
        return "redirect:/login";

    }

}
