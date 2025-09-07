package net.java.guides.magazine_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class opportunitees implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String title;
    private String company;
    private String type;
    private String Location;
    private Integer salary;
    private String contact;
   // @CreationTimestamp // ajoute automatiquement la date lors de l'insertion
    @Column(updatable = false)
    private LocalDateTime deadline;

}
