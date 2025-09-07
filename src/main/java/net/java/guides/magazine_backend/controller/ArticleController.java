package net.java.guides.magazine_backend.controller;


import net.java.guides.magazine_backend.entity.news;

import net.java.guides.magazine_backend.services.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Articles = news
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    @Autowired
    ArticleService articleService;

    //on peut faire request param pour apporter des parametre de ???
    @GetMapping("/recent")
    public List<news> getRecentArticle() {
        return articleService.getArticlesRecent();

    }
    //articles = news
    @GetMapping("/news")
    public ResponseEntity<List<news>> getAllArticles(){

        return new ResponseEntity<>(articleService.getAllArticle(), HttpStatus.OK);
    }
    @GetMapping("/news/{id}")
     public ResponseEntity <news> getArticleById(@PathVariable Long id) {
        news articles = articleService.getArticleById(id);
        if (articles != null) {
            return new ResponseEntity<>(articles, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

































    // si je veux traiter les exceptions je fais cette methodes
    /*
    le meme get mapping avec un nom de la requetee different pour ne pas avoir un chauvauchement des donnees
    alors
    try {
    List <news> newsList = articleService.getAllArticles
    //ceci pour faire le traitement
    // La liste on applique les methodes dediees a cette liste
    if (newsList.isEmpty)

      return new ResponseEntity<>(HttpStatus.NO_CONTENT)

   return la reponse correcte dans le code avant
       catch (Exception e) {
        // En cas d'erreur → on renvoie 500 avec un message
        return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
         */

}