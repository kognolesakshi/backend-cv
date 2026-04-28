package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.City;
import com.example.ProjectBackend.Repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CityService {
    @Autowired
    private CityRepository repo;

    public CityService(CityRepository repo) {
        this.repo = repo;
    }

    public City create(City c){
        return repo.save(c);
    }
    public List<City> getAll(){
        return repo.findAll();
    }

    public City getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public City update(Long id, City c){
        Optional<City> existing=repo.findById(id);

        if (existing.isPresent()) {
            City updated = existing.get();
            updated.setName(c.getName());
            return repo.save(updated);
        }
        return null;
    }
    public String delete(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return "City deleted successfully";
        }
        return "City not found";
    }
}
