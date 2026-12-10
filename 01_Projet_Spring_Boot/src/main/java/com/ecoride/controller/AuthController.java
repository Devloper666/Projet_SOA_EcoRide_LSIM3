package com.ecoride.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Expose les informations de l'utilisateur authentifié (nom et rôle).
 */
@RestController
@RequestMapping(value = "/api/me", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Authentification", description = "Informations sur l'utilisateur connecté et ses permissions")
public class AuthController {

    @GetMapping
    @Operation(summary = "Profil de l'utilisateur connecté", description = "Retourne le nom d'utilisateur et le rôle (ADMIN ou USER) de la session HTTP Basic.")
    public ResponseEntity<Map<String, String>> profil(Authentication authentication) {
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(a -> a.replace("ROLE_", ""))
                .findFirst()
                .orElse("USER");
        return ResponseEntity.ok(Map.of(
                "username", authentication.getName(),
                "role", role
        ));
    }
}
