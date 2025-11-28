package com.muscletrack.controller;

import com.muscletrack.dto.AuthRequest;
import com.muscletrack.dto.AuthResponse;
import com.muscletrack.dto.UserDTO;
import com.muscletrack.model.User;
import com.muscletrack.service.AuthService;
import com.muscletrack.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
        Optional<User> userOpt = authService.authenticate(authRequest.getEmail(), authRequest.getPassword());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            UserDTO userDTO = new UserDTO(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole(),
                    user.getCreatedAt()
            );

            AuthResponse response = new AuthResponse(
                    "fake-jwt-token-" + user.getId(),
                    "Connexion réussie",
                    userDTO
            );
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body("Email ou mot de passe incorrect");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("Un compte avec cet email existe déjà");
        }
        if (userService.existsByUsername(user.getUsername())) {
            return ResponseEntity.badRequest().body("Ce nom d'utilisateur est déjà pris");
        }

        User newUser = userService.createUser(user);
        UserDTO userDTO = new UserDTO(
                newUser.getId(),
                newUser.getUsername(),
                newUser.getEmail(),
                newUser.getRole(),
                newUser.getCreatedAt()
        );

        AuthResponse response = new AuthResponse(
                "fake-jwt-token-" + newUser.getId(),
                "Compte créé avec succès",
                userDTO
        );

        return ResponseEntity.ok(response);
    }
}