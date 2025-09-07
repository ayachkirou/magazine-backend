package net.java.guides.magazine_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data @AllArgsConstructor @NoArgsConstructor
public class User implements Serializable {
   @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   private String name;
   private String email;
   private String password;
    @Enumerated(EnumType.STRING)  // stocke le rôle en texte clair dans la DB
    private Role role;
}
