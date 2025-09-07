package net.java.guides.magazine_backend.controller;

import net.java.guides.magazine_backend.entity.news;
import net.java.guides.magazine_backend.services.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/admin/news")
public class AdminArticleController {

    @Autowired
    ArticleService articleService;
    @GetMapping
    public ResponseEntity<List<news>> getAllNews(){
        return new ResponseEntity<>(articleService.getAllArticle(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<news> createArticle(@RequestBody news article) {
        return new ResponseEntity<>(articleService.createArticle(article), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<news> updateArticle(@PathVariable Long id,@RequestBody news article ){
        news updated = articleService.updateArticle(id,article);
        return updated != null ? new ResponseEntity<>(updated,HttpStatus.OK)
                :new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable Long id) {
        boolean deleted = articleService.deleteArticle(id);
        return deleted
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
