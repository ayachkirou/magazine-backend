package net.java.guides.magazine_backend.services;

import net.java.guides.magazine_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordUpdater {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void encodeExistingPasswords() {
        userRepository.findAll().forEach(user -> {
            String pwd = user.getPassword();
            if (!pwd.startsWith("$2")) {  // pas encore encodé
                user.setPassword(passwordEncoder.encode(pwd));
                userRepository.save(user);
            }
        });
    }
}
