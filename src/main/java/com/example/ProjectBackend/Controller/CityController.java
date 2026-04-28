package com.example.ProjectBackend.Controller;

import com.example.ProjectBackend.Entity.City;
import com.example.ProjectBackend.Service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
@CrossOrigin(origins = "*")
public class CityController {
    @Autowired
    private final CityService service;

    public CityController(CityService service) {
        this.service = service;
    }
    @PostMapping
    public City createCity(@RequestBody City c) {
        return service.create(c);
    }

    // READ ALL
    @GetMapping
    public List<City> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public City get(@PathVariable Long id) {
        return service.getById(id);

    }

    // UPDATE
    @PutMapping("/{id}")
    public City update(@PathVariable Long id, @RequestBody City c) {
        return service.update(id, c);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }
}

