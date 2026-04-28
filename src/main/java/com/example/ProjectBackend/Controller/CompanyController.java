package com.example.ProjectBackend.Controller;

import com.example.ProjectBackend.Entity.Company;
import com.example.ProjectBackend.Service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "*")
public class CompanyController {
    @Autowired
    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Company> create(@RequestBody Company c) {
        System.out.println("Received Company: " + c.getName());
        System.out.println("Logo: " + c.getLogoUrl());

        return ResponseEntity.ok(service.create(c));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id)); }

    @GetMapping
    public ResponseEntity<List<Company>> all(){
        return ResponseEntity.ok(service.findAll());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Company> update(@PathVariable Long id, @RequestBody Company c) {
        return ResponseEntity.ok(service.update(id, c)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);  // call service
        return ResponseEntity.ok().body("Deleted Successfully");
    }
}
