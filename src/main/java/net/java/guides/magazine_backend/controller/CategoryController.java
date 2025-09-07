package net.java.guides.magazine_backend.controller;

import net.java.guides.magazine_backend.entity.categorieNews;
import net.java.guides.magazine_backend.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "http://localhost:5173")
public class CategoryController {
    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping
    public ResponseEntity<List<categorieNews>> getAllCategories(){
        List <categorieNews> category = categoryRepository.findAll();
        return new ResponseEntity<>(category, HttpStatus.OK);
    }
}
