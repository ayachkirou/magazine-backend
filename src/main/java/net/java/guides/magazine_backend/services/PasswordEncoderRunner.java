package net.java.guides.magazine_backend.services;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class PasswordEncoderRunner implements CommandLineRunner {

    @Autowired
    private PasswordUpdater passwordUpdater; // notre service que je t’ai montré

    @Override
    public void run(String... args) throws Exception {
        passwordUpdater.encodeExistingPasswords();
        System.out.println("Mots de passe existants encodés en BCrypt ✅");
    }
}
