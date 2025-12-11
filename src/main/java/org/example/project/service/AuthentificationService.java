package org.example.project.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.project.entity.Admin;
import org.example.project.entity.Client;
import org.example.project.entity.User;
import org.example.project.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthentificationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * INSCRIPTION D'UN NOUVEAU CLIENT
     */
    @Transactional
    public String registerClient(Client client, String confirmPassword) {
        log.info("Tentative d'inscription: {}", client.getEmail());

        // 1. Validation: mots de passe identiques ?
        if (!client.getPassword().equals(confirmPassword)) {
            return "Les mots de passe ne correspondent pas";
        }

        // 2. Email déjà utilisé ?
        if (userRepository.existsByEmail(client.getEmail())) {
            return "Un compte avec cet email existe déjà";
        }

        // 3. Téléphone déjà utilisé ?
        if (client.getPhoneNumber() != null &&
                !client.getPhoneNumber().isEmpty() &&
                userRepository.existsByPhoneNumber(client.getPhoneNumber())) {
            return "Un compte avec ce numéro existe déjà";
        }

        // 4. Hasher le mot de passe
        client.setPassword(passwordEncoder.encode(client.getPassword()));

        // 5. Initialisation par défaut
        client.setEnabled(true);
        client.setLocked(false);
        client.setEmailVerified(false);

        // 6. Sauvegarde
        userRepository.save(client);
        log.info("✅ Inscription réussie: {}", client.getEmail());

        return "SUCCESS"; // simple success indicator
    }
    @Transactional
    public String registerAdmin(Admin admin, String confirmPassword){
        log.info("Tentative d'inscription admin: {}", admin.getEmail());
        if (!admin.getPassword().equals(confirmPassword)) {
            return "Les mots de passe ne correspondent pas";
        }

        // 2. Email already used?
        if (userRepository.existsByEmail(admin.getEmail())) {
            return "Un compte avec cet email existe déjà";
        }

        // 3. Phone already used? (optional)
        if (admin.getPhoneNumber() != null &&
                !admin.getPhoneNumber().isEmpty() &&
                userRepository.existsByPhoneNumber(admin.getPhoneNumber())) {
            return "Un compte avec ce numéro existe déjà";
        }

        // 4. Hash password
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));

        // 5. Default admin settings
        admin.setEnabled(true);
        admin.setLocked(false);
        // other admin-specific fields...

        // 6. Save
        userRepository.save(admin);
        log.info("✅ Admin registered: {}", admin.getEmail());

        return "SUCCESS";
    }
}
