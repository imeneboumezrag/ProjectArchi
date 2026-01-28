package org.example.project.favorite.Service;

import org.example.project.Announce.entity.Announce;
import org.example.project.favorite.entity.Save_Announce;
import org.example.project.favorite.repository.SaveRepository;
import org.example.project.User.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SaveService {
    @Autowired
    private SaveRepository saveRepository;
    public boolean isSaved(Long userId, Integer announceId) {
        return saveRepository.existsByUserIdAndAnnounceId(userId, announceId);
    }

    public void addSave(User user, Announce announce) {
        if (!saveRepository.existsByUserIdAndAnnounceId(user.getId(), announce.getId())) {
            Save_Announce saved = new Save_Announce();
            saved.setUser(user);
            saved.setAnnounce(announce);
            saveRepository.save(saved);
        }
    }

    public void removeSave(User user, Announce announce) {

        Optional<Save_Announce> optionalSave =
                saveRepository.findByUserIdAndAnnounceId(user.getId(), announce.getId());

        if (optionalSave.isPresent()) {
            Save_Announce save = optionalSave.get();
            saveRepository.delete(save);
        }
        }
    public List<Announce> getUserFavorites(User user) {

        List<Save_Announce> savedAnn = saveRepository.findByUser(user);
        List<Announce> announces = new ArrayList<>();

        for (Save_Announce sav: savedAnn) {
            announces.add(sav.getAnnounce());
        }

        return announces;
    }
}
