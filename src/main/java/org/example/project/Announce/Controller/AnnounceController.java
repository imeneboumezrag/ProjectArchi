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
                               @AuthenticationPrincipal CustomUserDetails userDetails) {
       Long userId = userDetails.getUserId();
       announceService.createAnnounce(announce,subCategoryId,userId);



     return "redirect:/home"; //a revoir
 }
    @GetMapping("/announces")
    public String announces(Model model) {

        model.addAttribute("announces",
                announceService.filterAnnounces(null, null, null));
        model.addAttribute(
                "subCategories",
                subCatService.findAll()
        );
        return "/Announce/Announces";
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
