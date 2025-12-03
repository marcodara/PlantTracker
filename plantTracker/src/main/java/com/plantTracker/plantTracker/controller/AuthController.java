package com.plantTracker.plantTracker.controller;

import com.plantTracker.plantTracker.dto.*;
import com.plantTracker.plantTracker.model.*;
import com.plantTracker.plantTracker.repository.*;
import com.plantTracker.plantTracker.security.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private RuoloRepository ruoloRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            if (utenteRepository.findByEmail(request.getEmail()).isPresent()) {
                return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Email già registrata!"));
            }

            RuoloEntity ruoloUser = ruoloRepository.findByNome("ROLE_USER")
                    .orElseGet(() -> {
                        RuoloEntity newRole = new RuoloEntity();
                        newRole.setNome("ROLE_USER");
                        return ruoloRepository.save(newRole);
                    });

            UtenteEntity user = new UtenteEntity();
            user.setNome(request.getNome());
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setRuolo(ruoloUser);
            utenteRepository.save(user);

            logger.info("Nuovo utente registrato: {}", request.getEmail());
            return ResponseEntity.ok(Map.of("message", "Registrazione completata con successo!"));

        } catch (Exception e) {
            logger.error("Errore durante la registrazione: {}", e.getMessage());
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Errore durante la registrazione"));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getEmail(), 
                    request.getPassword()
                )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateToken(authentication.getName());

            UtenteEntity user = utenteRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

            logger.info("Login effettuato: {}", request.getEmail());

            return ResponseEntity.ok(new AuthResponse(
                jwt,
                user.getId(),
                user.getEmail(),
                user.getNome(),
                user.getRuolo().getNome()
            ));

        } catch (BadCredentialsException e) {
            logger.warn("Tentativo di login fallito per: {}", request.getEmail());
            return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Credenziali non valide"));
        } catch (Exception e) {
            logger.error("Errore durante il login: {}", e.getMessage());
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Errore durante il login"));
        }
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String token) {
        try {
            if (token != null && token.startsWith("Bearer ")) {
                String jwt = token.substring(7);
                String email = jwtUtils.extractUsername(jwt);
                
                return ResponseEntity.ok(Map.of(
                    "valid", true,
                    "email", email
                ));
            }
            return ResponseEntity.badRequest().body(Map.of("valid", false));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("valid", false));
        }
    }
}