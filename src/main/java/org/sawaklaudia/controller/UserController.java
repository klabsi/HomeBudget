package org.sawaklaudia.controller;

import lombok.AllArgsConstructor;
import org.sawaklaudia.dto.UserCredentialDTO;
import org.sawaklaudia.entities.UserCredential;
import org.sawaklaudia.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Long> register(@RequestBody UserCredentialDTO user) {
        UserCredential newUser = userService.register(user);
        return new ResponseEntity<>(newUser.getId(), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserCredentialDTO user) {
        String token = userService.generateToken(user.username(), user.password());
        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, token)
                .build();
    }
}
