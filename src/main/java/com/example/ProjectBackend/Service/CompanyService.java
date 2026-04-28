package com.example.ProjectBackend.Service;


import com.example.ProjectBackend.Entity.Company;
import com.example.ProjectBackend.Repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CompanyService {

    @Autowired
    private final CompanyRepository repo;

    public CompanyService(CompanyRepository repo) {
        this.repo=repo;
    }
    public Company create(Company c) {
        if (c.getName() != null && repo.existsByName(c.getName())) {
            throw new RuntimeException("Company already exists");
        }
        return repo.save(c);
    }

    public List<Company> findAll() {
        return repo.findAll();
    }

    public Company findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Company Not Found"));
    }

    public Company update(Long id, Company c) {
        Company company = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Company Not Found"));

        company.setName(c.getName());
        company.setLogoUrl(c.getLogoUrl());
        return repo.save(company);
    }

    public ResponseEntity<?> delete(Long id) {
        Optional<Company> byId = repo.findById(id);
        if (byId.isPresent()) {
            repo.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Record Deleted"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "Category Not Found"));
    }

}
