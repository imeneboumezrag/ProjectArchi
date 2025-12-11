package org.example.project.Service;

import lombok.RequiredArgsConstructor;
import org.example.project.entity.Announce;
import org.example.project.entity.SubCategory;
import org.example.project.repository.AnnounceRepository;
import org.example.project.repository.ImageRepository;
import org.example.project.repository.SubCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnounceService {
@Autowired
private AnnounceRepository annRep;
@Autowired
private SubCategoryRepository subCRep;

public Announce createAnnounce(Announce announce , Integer subCategoryId) {
    SubCategory sub = subCRep.findById(subCategoryId)
            .orElseThrow(()-> new IllegalArgumentException("Sub category id not found."));
    announce.setSubCategory(sub); //associer la sub category trouver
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
}
