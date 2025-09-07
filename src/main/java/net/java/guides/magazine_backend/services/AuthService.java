package net.java.guides.magazine_backend.services;

import net.java.guides.magazine_backend.DTOs.AuthResponse;
import net.java.guides.magazine_backend.DTOs.LoginRequest;
import net.java.guides.magazine_backend.DTOs.SignUpRequest;
import net.java.guides.magazine_backend.entity.Role;
import net.java.guides.magazine_backend.entity.User;
import net.java.guides.magazine_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService; // Vous devez créer cette classe

    public User signup(SignUpRequest request) {
        // Vérifier si l'email existe déjà
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("L'email est déjà utilisé");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER); // Par défaut un utilisateur normal
        return userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        try {
            System.out.println("Tentative login pour : " + request.getEmail());
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
            System.out.println("Authentication OK");

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

            UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority( user.getRole().name()))
            );

            String token = jwtService.generateToken(userDetails);
            System.out.println("Token généré : " + token);

            return new AuthResponse(token, user.getRole().name());
        } catch (Exception e) {
            e.printStackTrace();  // <-- ça imprimera l’erreur complète dans la console
            throw e;
        }
    }

}