package com.example.ProjectBackend.Controller;

import com.example.ProjectBackend.DTO.LoginRequest;
import com.example.ProjectBackend.Entity.Hospital;
import com.example.ProjectBackend.Repository.HospitalRepository;
import com.example.ProjectBackend.Service.HospitalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {
    private final HospitalService service;
    private final HospitalRepository hospitalRepo;

    public HospitalController(HospitalService service, HospitalRepository hospitalRepo) {
        this.service = service;
        this.hospitalRepo = hospitalRepo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Hospital h){
        return ResponseEntity.ok(service.create(h));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){

        Optional<Hospital> h = hospitalRepo.findByEmail(request.getEmail());

        if(h.isPresent()){
            Hospital hospital = h.get();

            if (
                    hospital.getPassword() != null &&
                            hospital.getPassword().equals(request.getPassword())
            ) {
                hospital.setPassword(null);
                return ResponseEntity.ok(hospital);
            }
        }

        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @PostMapping
    public Hospital create(@RequestBody Hospital h) {
        return service.create(h);
    }
    @GetMapping
    public  List<Hospital>getAll(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Hospital get(@PathVariable Long id) {
        return service.getById(id);
    }
    @PutMapping("/{id}")
    public  Hospital update(@PathVariable Long id, @RequestBody Hospital h){
        return service.update(id, h);
    }
    @DeleteMapping("{id}")
    public String delete(@PathVariable Long id){
        return  service.delete(id);
    }
    @GetMapping("/city/{cityId}")
    public List<Hospital> getByCity(@PathVariable Long cityId) {
        return hospitalRepo.findByCityId(cityId);
    }
}
