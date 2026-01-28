package org.example.project.Saller.controller;

import org.example.project.Announce.entity.Announce;
import org.example.project.User.entity.Client;
import org.springframework.ui.Model;
import org.example.project.Announce.Service.AnnounceService;
import org.example.project.User.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class SallerController {
    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AnnounceService announceService;

    @GetMapping("/user/{id}")
    public String showPublicProfile(@PathVariable Long id, Model model) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        String memberSince = client.getCreatedAt().format(DateTimeFormatter.ofPattern("MMMM yyyy"));
        List<Announce> announces = announceService.getAnnouncesByUserId(id);
        model.addAttribute("user", client);
        model.addAttribute("announces", announces);
        model.addAttribute("memberSince", memberSince);

        return "SallerProfil";
    }
}
