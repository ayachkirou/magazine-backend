package net.java.guides.magazine_backend.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class JwtService {

    private static final String SECRET_KEY = Base64.getEncoder().encodeToString("my-secret-key-12345678901234567890".getBytes());

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Méthode pour extraire les rôles du token
    public String extractRoles(String token) {
        try {
            Claims claims = extractAllClaims(token);
            // Vérifier si le claim "roles" existe
            if (claims.containsKey("roles")) {
                return claims.get("roles", String.class);
            }
            // Pour la compatibilité avec les anciens tokens
            return "";
        } catch (Exception e) {
            // En cas d'erreur (token invalide, expiré, etc.)
            return "";
        }
    }

    // Méthode pour extraire les rôles sous forme de liste
    public List<String> extractRolesList(String token) {
        String rolesString = extractRoles(token);
        if (rolesString == null || rolesString.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.asList(rolesString.split(","));
    }

    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails);
    }

    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        // Ajouter les rôles aux claims
        Map<String, Object> claims = new HashMap<>(extraClaims);
        String roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        claims.put("roles", roles);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24 heures
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    // Méthode pour vérifier si un token a un rôle spécifique
    public boolean hasRole(String token, String role) {
        List<String> roles = extractRolesList(token);
        return roles.contains(role);
    }

    // Méthode pour vérifier si un token a un des rôles spécifiés
    public boolean hasAnyRole(String token, String... roles) {
        List<String> tokenRoles = extractRolesList(token);
        return Arrays.stream(roles).anyMatch(tokenRoles::contains);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}