package org.example.project.User.service;

import lombok.RequiredArgsConstructor;
import org.example.project.User.entity.Client;
import org.example.project.User.repository.ClientRepository;
import org.example.project.User.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
@RequiredArgsConstructor
@Service
public class UpdateProfil {

    @Autowired
    private ClientRepository clientRepository;
    private final UserRepository userRepository;

    // Use the logged-in user's email to fetch the client
    public Client updateClient(Client updatedClient, String loggedInEmail) {
        Optional<Client> optionalClient = clientRepository.findByEmail(loggedInEmail);

        Client existingClient = optionalClient.orElseThrow(
                () -> new RuntimeException("Client not found with email: " + loggedInEmail)
        );

        /// Only update fields if they are non-null / non-empty
        if (updatedClient.getUserName() != null && !updatedClient.getUserName().isBlank()) {
            existingClient.setUserName(updatedClient.getUserName());
        }

        if (updatedClient.getPhoneNumber() != null && !updatedClient.getPhoneNumber().isBlank()) {
            existingClient.setPhoneNumber(updatedClient.getPhoneNumber());
        }

        if (updatedClient.getWilaya() != null && !updatedClient.getWilaya().isBlank()) {
            existingClient.setWilaya(updatedClient.getWilaya());
        }

        // Add more fields as needed

        return clientRepository.save(existingClient);
    }
    @Transactional
    public void deleteByEmail(String email){
    userRepository.deleteByEmail(email);
    }
}
