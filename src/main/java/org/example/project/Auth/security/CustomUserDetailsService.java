package org.example.project.Auth.security;

import org.example.project.User.entity.User;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.project.User.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
  private final UserRepository userRepository;
  @Override
    @Transactional(readOnly= true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
     User user= userRepository.findByEmail(email)
             .orElseThrow(() -> new UsernameNotFoundException("User not found with email"+ email));
     return new CustomUserDetails(user);
  }
    @Transactional(readOnly = true)
    public UserDetails loadUserById(Long id){
      User user = userRepository.findById(id)
              .orElseThrow(()-> new UsernameNotFoundException("User not found with id"+id));
      return new CustomUserDetails(user);
  }
}
