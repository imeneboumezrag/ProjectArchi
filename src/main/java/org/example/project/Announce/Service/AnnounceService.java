package org.example.project.Announce.Service;

import lombok.RequiredArgsConstructor;
import org.example.project.Announce.entity.Announce;
import org.example.project.Announce.entity.Image;
import org.example.project.Announce.entity.SubCategory;
import org.example.project.Announce.repository.AnnounceRepository;
import org.example.project.Announce.repository.ImageRepository;
import org.example.project.Announce.repository.SubCategoryRepository;
import org.example.project.User.entity.Client;
import org.example.project.User.entity.User;
import org.example.project.User.repository.ClientRepository;
import org.example.project.User.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
@Autowired
private final ImageRepository imageRep;


public Announce createAnnounce(Announce announce , Integer subCategoryId, Long userId ) {
    Client client = clientRep.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

    SubCategory sub = subCRep.findById(subCategoryId)
            .orElseThrow(() -> new IllegalArgumentException("Sub category id not found."));
    announce.setSubCategory(sub);
    announce.setClient(client);
    return annRep.save(announce);
}
public Announce getById(int id){
    return annRep.findById(id)
            .orElseThrow(()-> new IllegalArgumentException("Announce not found."));
}
public List<Announce> getALL(){
    return annRep.findAll();
}
public Announce updateAnnounce(int id, Announce Upannounce){
     Announce existing= getById(id);

     existing.setTitle(Upannounce.getTitle());
     existing.setDescription(Upannounce.getDescription());
     existing.setPrice(Upannounce.getPrice());
     existing.setTypePrice(Upannounce.getTypePrice());
     existing.setStatus(Upannounce.getStatus());
     existing.setWilaya(Upannounce.getWilaya());
     existing.setCommune(Upannounce.getCommune());
     existing.setFullAddress(Upannounce.getFullAddress());
     existing.setCreationDate(Upannounce.getCreationDate());
     return annRep.save(existing);
}
public void deleteAnnounce(int id){
    annRep.deleteById(id);
}
    public List<Announce> getByWilaya(String wilaya) {
        return annRep.findByWilaya(wilaya);
    }

    public List<Announce> getBySubCategory(Integer id) {

        return annRep.findBySubCategory_SubCategoryId(id);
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

    public List<Announce> getAnnouncesByUserId(Long clientId) {
        return annRep.findByClientId(clientId);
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
