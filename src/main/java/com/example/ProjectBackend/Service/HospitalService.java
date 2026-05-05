package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.City;
import com.example.ProjectBackend.Entity.Hospital;
import com.example.ProjectBackend.Repository.CityRepository;
import com.example.ProjectBackend.Repository.HospitalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalService {
    private final HospitalRepository hospitalRepo;
    private final CityRepository cityRepo;

    public HospitalService(HospitalRepository hospitalRepo, CityRepository cityRepo) {
        this.hospitalRepo = hospitalRepo;
        this.cityRepo = cityRepo;
    }


    public Hospital create(Hospital h) {

        if (hospitalRepo.findByEmail(h.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        if (h.getCity() != null && h.getCity().getId() != null) {
            City c = cityRepo.findById(h.getCity().getId())
                    .orElseThrow(() -> new RuntimeException("City not found"));
            h.setCity(c);
        }

        h.setStatus("active");

        return hospitalRepo.save(h);
    }

    public List<Hospital> getAll() {
        return hospitalRepo.findAll();
    }
    public Hospital getById(Long id) {
        return hospitalRepo.findById(id).orElse(null);
    }

    public Hospital update(Long id, Hospital h){
        Optional<Hospital> existing = hospitalRepo.findById(id);

        if (existing.isPresent()) {
            Hospital hospital = existing.get();

            hospital.setAddress(hospital.getAddress());
            hospital.setContactNo(hospital.getContactNo());
            hospital.setImage(h.getImage());

            if (hospital.getPassword() != null && !hospital.getPassword().isEmpty()) {
                hospital.setPassword(hospital.getPassword());
            }
            return hospitalRepo.save(h);
        }

        return null;
    }

    public String delete(Long id){
        if (hospitalRepo.existsById(id)) {
            hospitalRepo.deleteById(id);
            return "Hospital deleted successfully";
        }
        return "Hospital not found";
    }
    }



