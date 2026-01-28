package org.example.project.Announce.Controller;

import lombok.RequiredArgsConstructor;
import org.example.project.Announce.Service.AnnounceService;
import org.example.project.User.entity.Client;
import org.example.project.favorite.Service.SaveService;
import org.example.project.Announce.Service.SubCatService;
import org.example.project.Announce.entity.Announce;
import org.example.project.User.entity.User;
import org.example.project.User.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class AnnounceController {
    private final AnnounceService announceService;
    private final SubCatService subCatService;

    @GetMapping("/announce/new")
    public String showannounceForm(Model model) {
        model.addAttribute("announce", new Announce());
        model.addAttribute("subCategory", subCatService.findAll());
        return "/Announce/AddAnnounces";
    }

    @PostMapping("/announce/addNew")
    public String saveAnnounce(@ModelAttribute Announce announce,
                               @RequestParam("subCategoryId") Integer subCategoryId,
                               @RequestParam(value = "imageFiles", required = false) List<MultipartFile> imageFiles,
                               RedirectAttributes redirectAttributes,
                               @AuthenticationPrincipal CustomUserDetails userDetails) {

        try {

            announceService.createAnnounce(
                    announce,
                    subCategoryId,
                    userDetails.getUserId(),
                    imageFiles
            );
            redirectAttributes.addFlashAttribute("success", "Annonce créée avec succès!");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la création: " + e.getMessage());
        }

        return "redirect:/homepage";
    }

    @GetMapping("/announce/update/{id}")
    public String showUpdateEditForm(Model model, @PathVariable Integer id) {
        Announce announce = announceService.getById(id);
        model.addAttribute("announce", announce);
        model.addAttribute("subCategory", subCatService.findAll());
        return "/Announce/UpdateAnnounce";
    }

    @PostMapping("/announce/update/{id}")
    public String updateAnnounce(@PathVariable Integer id,
                                 @ModelAttribute Announce announce,
                                 @RequestParam("subCategoryId") Integer subCategoryId,
                                 @RequestParam(value = "imageFiles", required = false) List<MultipartFile> imageFiles,
                                 @RequestParam(value = "keepExistingImages", defaultValue = "false") boolean keepExistingImages,
                                 RedirectAttributes redirectAttributes) {
        try {
            announceService.updateAnnounce(
                    id,
                    announce,
                    subCategoryId,
                    imageFiles,
                    keepExistingImages
            );
            redirectAttributes.addFlashAttribute("success", "Annonce mise à jour avec succès!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la mise à jour: " + e.getMessage());
            e.printStackTrace();
        }
        return "redirect:/client/profil";
    }

    @PostMapping("/announce/delete/{id}")
    public String deleteAnnounce(@PathVariable Integer id,
                                 RedirectAttributes redirectAttributes) {
        try {
            announceService.deleteAnnounce(id);
            redirectAttributes.addFlashAttribute("success", "Annonce supprimée avec succès!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression: " + e.getMessage());
            e.printStackTrace();
        }

        return "redirect:/client/profil";
    }


@GetMapping("/announce/details/{id}")
    public String showAnnounceDetails(@PathVariable Integer id, Model model,
                                      @AuthenticationPrincipal CustomUserDetails userDetails) {
        Announce announce = announceService.getById(id);
        model.addAttribute("announce", announce);
        model.addAttribute("subCategory", subCatService.findAll());
    if (userDetails != null) {
        model.addAttribute("principalId", userDetails.getUserId());
    }
        return "/Announce/AnnounceDetails";
    }

    @Autowired
    private SaveService saveService;
    @PostMapping("/favorites/{announceId}")
    public String toggleSave(
            @PathVariable Integer announceId,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Announce announce = announceService.getById(announceId);
        User user = userDetails.getUser();

        saveService.addSave(user, announce);

        return "added";
    }
    @PostMapping("/favorites/remove/{announceId}")
    public String removeFavorie(
            @PathVariable Integer announceId,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Announce announce = announceService.getById(announceId);
        User user = userDetails.getUser();

        saveService.removeSave(user, announce);

        return "removed";
    }
    @GetMapping("announce/filter")
    public String filterAnnounces( @RequestParam(required = false) Long subCategory,
                                   @RequestParam(required = false) Double minPrice,
                                   @RequestParam(required = false) Double maxPrice,
                                   Model model){
        List<Announce> announces = announceService.filterAnnounces(subCategory, minPrice, maxPrice);
        model.addAttribute("announces", announces);
        return "/Announce/Announces";

    }
    @GetMapping("/announce/search")
    public String search(@RequestParam String keyword, Model model){
        List<Announce> announces = announceService.search(keyword);
        model.addAttribute("announces", announces);
        model.addAttribute("keyword", keyword);
        return "/Announce/Announces";
    }

}