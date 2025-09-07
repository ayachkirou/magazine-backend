package net.java.guides.magazine_backend.repository;

import net.java.guides.magazine_backend.entity.User;
import net.java.guides.magazine_backend.entity.categorieNews;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository <categorieNews,Long>{
}
