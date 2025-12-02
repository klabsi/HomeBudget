package org.sawaklaudia.service;

import lombok.AllArgsConstructor;
import org.sawaklaudia.dto.UserCredentialDTO;
import org.sawaklaudia.entities.AccountDetails;
import org.sawaklaudia.entities.UserCredential;
import org.sawaklaudia.repositories.AccountDetailsRepository;
import org.sawaklaudia.repositories.UserCredentialRepository;
import org.sawaklaudia.springsecurity.JWTService;
import org.sawaklaudia.springsecurity.Role;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserService {

    private PasswordEncoder passwordEncoder;
    private final UserCredentialRepository userCredentialRepository;
    private final AccountDetailsRepository accountDetailsRepository;
    private AuthenticationManager authenticationManager;
    private JWTService jwtService;

    public UserCredential register(UserCredentialDTO userDTO) {
        AccountDetails accountDetails = accountDetailsRepository.findByRole(Role.ROLE_USER);

        UserCredential userCredential = UserCredential.builder()
                .username(userDTO.username())
                .password_hash(passwordEncoder.encode(userDTO.password()))
                .accountDetails(accountDetails)
                .build();

        return userCredentialRepository.save(userCredential);
    }

    public String generateToken(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        UserCredential byUsername = userCredentialRepository.findByUsername(username);
        return jwtService.generateToken(username, byUsername.getId(), authentication);
    }
}