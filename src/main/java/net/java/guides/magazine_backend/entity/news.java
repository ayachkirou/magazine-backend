package net.java.guides.magazine_backend.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class news implements Serializable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String content;
    private String auteur;
    private String status;
    @CreationTimestamp // ajoute automatiquement la date lors de l'insertion
    @Column(updatable = false)
    private LocalDateTime datePub;
    @ManyToOne
    @JsonIgnoreProperties("news")
    @JoinColumn(name = "categorie_id")
    private categorieNews category;


}
