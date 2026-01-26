package org.example.project.User.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.project.Announce.Service.AnnounceService;
import org.example.project.Announce.entity.Announce;
import org.example.project.Announce.repository.AnnounceRepository;
import org.example.project.User.entity.Admin;
import org.example.project.User.entity.Client;
import org.example.project.User.repository.ClientRepository;
import org.example.project.User.repository.UserRepository;
import org.example.project.User.service.AuthentificationService;
import org.example.project.User.service.UpdateProfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import java.security.Principal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    private UserRepository userRepository;
    private final AuthentificationService authenticationService;
    private final AuthenticationManager authenticationManager;
    private final UpdateProfil updateProfil;
    @Autowired
    private ClientRepository clientRepository;
    private final AnnounceService announceService;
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
            return "Auth/adminSignup";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Admin registered! You can now log in.");
        return "redirect:/login";

    }
    @GetMapping("/client/profil")
    public String showProfilPage(Model model, Principal principal){

        String email= principal.getName();
        // Fetch user as Optional
        Optional<Client> optionalUser = clientRepository.findByEmail(email);

        // Unwrap Optional safely if present and cast to Client
        if (optionalUser.isPresent() ) {
            Client client = optionalUser.get();
            String memberSince = client.getCreatedAt().format(DateTimeFormatter.ofPattern("MMMM yyyy"));
            model.addAttribute("memberSince", memberSince);
            model.addAttribute("user", client);
            List<Announce> announces = announceService.getAnnouncesByUserId(client.getId());
            model.addAttribute("announces", announces);
        }

        return "Auth/profil";
    }
    @GetMapping("/client/profil/update")
    public String showUpdateProfil(Model model, Principal principal) {

        String email = principal.getName();
        // Fetch user as Optional
        Optional<Client> optionalUser = clientRepository.findByEmail(email);

        // Unwrap Optional safely if present and cast to Client
        if (optionalUser.isPresent()) {
            Client client = optionalUser.get();
            String memberSince = client.getCreatedAt().format(DateTimeFormatter.ofPattern("MMMM yyyy"));
            model.addAttribute("memberSince", memberSince);
            model.addAttribute("user", client);
        }
        return "Auth/updateProfil";
    }

        @PostMapping("/client/profil/update")
    public String updateProfil(@ModelAttribute("user") Client client, Principal principal) {

        // Use logged-in user email to update the correct client
        updateProfil.updateClient(client, principal.getName());

        // Redirect back to profile page
        return "redirect:/client/profil";
    }
    @PostMapping("/user/profil/delete")
    public String deleteProfile(Authentication authentication) {

        String email = authentication.getName(); // or username
        updateProfil.deleteByEmail(email);

        return "redirect:/logout";
    }


}
