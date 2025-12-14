package org.example.project.Announce.Controller;

import lombok.RequiredArgsConstructor;
import org.example.project.Announce.Service.AnnounceService;
import org.example.project.Announce.Service.SubCatService;
import org.example.project.Announce.entity.Announce;
import org.example.project.Announce.entity.Image;
import org.example.project.User.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
                               @AuthenticationPrincipal CustomUserDetails userDetails) {
       Long userId = userDetails.getUserId();
       announceService.createAnnounce(announce,subCategoryId,userId);



     return "redirect:/home"; //a revoir
 }
}
