package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.Category;
import com.example.ProjectBackend.Repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    public Category create(Category c) {
        if (c.getName() != null && repo.existsByName(c.getName())) {
            throw new RuntimeException("Category already exists");
        }
        return repo.save(c);
    }

    public List<Category> findAll() {
        return repo.findAll();
    }

    public Category findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Category Not Found"));
    }

    public Category update(Long id, Category c) {
        Category category = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category Not Found"));

        category.setName(c.getName());
        category.setImageUrl(c.getImageUrl());

        return repo.save(category);
    }

    public ResponseEntity<?> delete(Long id) {
        Optional<Category> byId = repo.findById(id);
        if (byId.isPresent()) {
            repo.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Record Deleted"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "Category Not Found"));
    }


}
