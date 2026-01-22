package org.sawaklaudia.service;

import lombok.AllArgsConstructor;
import org.sawaklaudia.entities.UserCredential;
import org.sawaklaudia.repositories.UserCredentialRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserInfoService implements UserDetailsService {

    private final UserCredentialRepository userCredentialRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserCredential userCredential = userCredentialRepository.findByUsername(username);
        return User.builder()
                .username(userCredential.getUsername())
                .password(userCredential.getPassword_hash())
                .authorities(userCredential.getAccountDetails().getRole().toString())
                .build();
    }
}
