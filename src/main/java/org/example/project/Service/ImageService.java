package org.example.project.Service;

import lombok.RequiredArgsConstructor;
import org.example.project.entity.Announce;
import org.example.project.entity.Image;
import org.example.project.repository.AnnounceRepository;
import org.example.project.repository.ImageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageRepository imageRep;
    private final AnnounceRepository announceRep;

    public Image addImage(Image image,  Integer announceId) {
        Announce announce = announceRep.findById(announceId)
                .orElseThrow(() -> new RuntimeException("Announce not found"));
        image.setAnnounce(announce);
        return imageRep.save(image);
    }
   public List<Image> findByAnnounceId(Integer announceId) {
        return imageRep.findByAnnounce_Id(announceId);
   }
   public Image updateImage(Integer imageId, String newUrl ) {
        Image img = imageRep.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        img.setUrl(newUrl);
        return imageRep.save(img);
   }
   public void delete(Integer imageId){
        imageRep.deleteById(imageId);
   }

}
