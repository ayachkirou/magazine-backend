package net.java.guides.magazine_backend.services;

import net.java.guides.magazine_backend.entity.categorieNews;
import net.java.guides.magazine_backend.entity.news;
import net.java.guides.magazine_backend.repository.CategoryRepository;
import net.java.guides.magazine_backend.repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    @Autowired
    NewsRepository newsRepository;
    @Autowired
   CategoryRepository categoryRepository;
    //ici on a fait passer le parametre de trie dans la methode pour qu il puisse etre definit dans l appel de la methode dans le repo
    public List<news> getAllArticle() {

        return  newsRepository.findAll();
    }
    public List<news> getArticlesRecent() {
        return newsRepository.findTop5ByOrderByDatePubDesc();
    }

    public news getArticleById(Long id) {
        return newsRepository.findArticleById(id);
    }
//cette methode cree une entite d article
    public news createArticle(news article) {
        if (article.getCategory() != null && article.getCategory().getId() != null) {
            categorieNews cat = categoryRepository.findById(article.getCategory().getId()).orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
            article.setCategory(cat);
        }

        return newsRepository.save(article);
    }
    //Crud d update
    public news updateArticle(Long id,news updatedArticle){

        news existing = newsRepository.findArticleById(id);
        if (existing != null) {
            existing.setTitre(updatedArticle.getTitre());
            existing.setContent(updatedArticle.getContent());
            existing.setAuteur(updatedArticle.getAuteur());
            existing.setStatus(updatedArticle.getStatus());
            if (updatedArticle.getCategory() != null && updatedArticle.getCategory().getId() != null) {
                categorieNews cat = categoryRepository.findById(updatedArticle.getCategory().getId())
                        .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
                existing.setCategory(cat);
            }
            existing.setDatePub(updatedArticle.getDatePub());
            return newsRepository.save(existing);
        }
        return null;

    }
    public boolean deleteArticle(Long id){
        if(newsRepository.existsById(id)){
            newsRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
