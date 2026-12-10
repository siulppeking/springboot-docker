package com.example.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GoogleAuthService {

    private final RestClient restClient;

    public GoogleAuthService() {
        this.restClient = RestClient.create("https://www.googleapis.com");
    }

    public record GoogleUserInfo(
            String sub,
            String email,
            boolean email_verified,
            String name,
            String picture
    ) {
    }

    public GoogleUserInfo verifyAccessToken(String accessToken) {
        try {
            return restClient.get()
                    .uri("/oauth2/v3/userinfo")
                    .header("Authorization", "Bearer " + accessToken)
                    .retrieve()
                    .body(GoogleUserInfo.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Access token de Google inválido o expirado", e);
        }
    }
}