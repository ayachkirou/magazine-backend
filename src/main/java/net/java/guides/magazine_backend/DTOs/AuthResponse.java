package net.java.guides.magazine_backend.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//DTOs ares reserved to transport data from back to frontend without exposing necessary data into the browser
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private String role;

    public AuthResponse(String token) {
        this.token = token;
    }
}
