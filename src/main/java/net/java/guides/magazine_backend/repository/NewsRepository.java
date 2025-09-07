package net.java.guides.magazine_backend.repository;

import net.java.guides.magazine_backend.entity.User;
import net.java.guides.magazine_backend.entity.categorieNews;
import net.java.guides.magazine_backend.entity.news;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface NewsRepository extends JpaRepository <news,Long>{
    public List<news> findTop5ByOrderByDatePubDesc();

    public news findArticleById(Long id);

}