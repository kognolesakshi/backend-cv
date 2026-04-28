package com.example.ProjectBackend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ProjectBackend.Entity.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name);
}