package org.example.project.Controller;

import lombok.RequiredArgsConstructor;
import org.example.project.Service.AnnounceService;
import org.example.project.Service.SubCatService;
import org.example.project.entity.Announce;
import org.example.project.entity.SubCategory;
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
        return "AddAnnounces";
    }
 @PostMapping("/announce/addNew")
    public String saveAnnounce(@ModelAttribute Announce announce,
                               @RequestParam("subCategoryId") Integer subCategoryId) {
       announceService.createAnnounce(announce,subCategoryId);
       return "redirect:/home"; //a revoir
 }
}
