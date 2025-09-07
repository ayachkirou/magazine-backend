package net.java.guides.magazine_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // applique CORS sur toutes les routes
                        .allowedOrigins("http://localhost:5173") // autorise ton front React
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // méthodes HTTP autorisées
                        .allowedHeaders("*") // tous les headers sont permis
                        .allowCredentials(true); // autoriser les cookies / tokens si besoin
            }
        };
    }
}
