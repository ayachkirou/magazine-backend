package net.java.guides.magazine_backend.DTOs;

import lombok.Data;

@Data
public class SignUpRequest {
    private String name;
    private String email;
    private String password;
}
