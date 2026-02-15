package org.example.project.Announce.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.project.Announce.entity.Announce;
import org.example.project.Announce.entity.Image;
import org.example.project.Announce.entity.SubCategory;
import org.example.project.Announce.repository.AnnounceRepository;
import org.example.project.Announce.repository.SubCategoryRepository;
import org.example.project.User.entity.Client;
import org.example.project.User.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AnnounceService {
    @Autowired
    private final AnnounceRepository annRep;
    @Autowired
    private final SubCategoryRepository subCRep;
    @Autowired
    private final ClientRepository clientRep;

    private final CloudinaryService cloudinaryService;

    @Transactional
    public Announce createAnnounce(Announce announce , Integer subCategoryId, Long userId , List<MultipartFile> imageFiles) throws IOException {
        Client client = clientRep.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        SubCategory sub = subCRep.findById(subCategoryId)
                .orElseThrow(() -> new IllegalArgumentException("Sub category id not found."));
        announce.setSubCategory(sub);
        announce.setClient(client);

        if (imageFiles != null && !imageFiles.isEmpty()) {
            for (MultipartFile file : imageFiles) {
                if (!file.isEmpty()) {

                    String imageUrl = cloudinaryService.uploadImage(file);

                    Image image = new Image();
                    image.setUrl(imageUrl);

                    announce.addImage(image);
                }
            }
        }
        return annRep.save(announce);
    }
    public Announce getById(int id){
        return annRep.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Announce not found."));
    }

    public List<Announce> getALL(){
        return annRep.findAll();
    }
    @Transactional
    public Announce updateAnnounce(int id,
                                   Announce Upannounce,
                                   Integer subCategoryId,
                                   List<MultipartFile> imageFiles,
                                   boolean keepExistingImages) throws IOException {
        Announce existing= annRep.findById(id)
                .orElseThrow(() -> new RuntimeException("Announce not found"));;

        existing.setTitle(Upannounce.getTitle());
        existing.setDescription(Upannounce.getDescription());
        existing.setPrice(Upannounce.getPrice());
        existing.setTypePrice(Upannounce.getTypePrice());
        existing.setStatus(Upannounce.getStatus());
        existing.setWilaya(Upannounce.getWilaya());
        existing.setCommune(Upannounce.getCommune());
        existing.setFullAddress(Upannounce.getFullAddress());
        if (subCategoryId != null) {
            SubCategory sub = subCRep.findById(subCategoryId)
                    .orElseThrow(() -> new IllegalArgumentException("Sub category not found"));
            existing.setSubCategory(sub);
        }
        if (!keepExistingImages) {
            existing.getImages().clear();
        }
        if(imageFiles != null && !imageFiles.isEmpty()) {
            for (MultipartFile file : imageFiles) {
                if (!file.isEmpty()) {
                    String imageUrl = cloudinaryService.uploadImage(file);
                    Image image = new Image();
                    image.setUrl(imageUrl);

                    existing.addImage(image);
                }
            }
        }
        return annRep.save(existing);
    }
    @Transactional
    public void deleteAnnounce(int id){
        Announce announce = annRep.findById(id)
                .orElseThrow(() -> new RuntimeException("Announce not found"));
        annRep.deleteById(id);
    }

    public List<Announce> getAnnouncesByUserId(Long clientId) {
        return annRep.findByClientId(clientId);
    }

    public List<Announce> getByWilaya(String wilaya) {
        return annRep.findByWilaya(wilaya);
    }
    public List<Announce> getBySubCategory(Integer subCategoryId) {
        return annRep.findBySubCategory_SubCategoryId(subCategoryId);
    }

    public List<Announce> getAnnouncesByCategory(Integer categoryId) {
        return annRep.findBySubCategory_Category_CategoryId(categoryId);
    }

    public List<Announce> searchByTitle(String keyword) {
        return annRep.findByTitleContaining(keyword);
    }

    public List<Announce> getLatest() {
        return annRep.findAllByOrderByCreationDateDesc();
    }
    public List<Announce> findByStatus(String status){
        return annRep.findByStatus(status);
    }
    public List<Announce> filterAnnounces(Long subCategoryId,
                                          Double minPrice, Double maxPrice){
        return annRep.filterAnnounces(subCategoryId, minPrice, maxPrice);
    }
    public List<Announce> search(String keyword){
        if (keyword==null || keyword.isBlank()) return annRep.findAll();
        return annRep.searchByTitle(keyword);
    }
    public void deleteById(Long id) {
        annRep.deleteById(Math.toIntExact(id));
    }
}