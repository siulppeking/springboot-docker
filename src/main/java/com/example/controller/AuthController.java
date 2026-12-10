package com.example.controller;

import com.example.service.GoogleAuthService;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final GoogleAuthService googleAuthService;

    public AuthController(GoogleAuthService googleAuthService) {
        this.googleAuthService = googleAuthService;
    }

    @PostMapping("/google")
    public ResponseEntity<?> loginWithGoogle(@RequestBody Map<String, String> request) {
        String accessToken = request.get("token");
        var userInfo = googleAuthService.verifyAccessToken(accessToken);

        if (!userInfo.email_verified()) {
            return ResponseEntity.badRequest().body("El correo de Google no está verificado");
        }

        // 1. Buscar o registrar al usuario en tu BD usando userInfo.email() o userInfo.sub()
        // 2. Generar tu propio JWT (con JJWT)
        String jwt = "tu_jwt_generado";

        return ResponseEntity.ok(Map.of(
                "token", jwt,
                "email", userInfo.email(),
                "nombre", userInfo.name(),
                "foto", userInfo.picture()
        ));
    }
}
