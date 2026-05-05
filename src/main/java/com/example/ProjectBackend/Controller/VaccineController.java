package com.example.ProjectBackend.Controller;

import com.example.ProjectBackend.Entity.Vaccine;
import com.example.ProjectBackend.Service.VaccineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("api/vaccine")
public class VaccineController {
    @Autowired
    private VaccineService vaccineService;

    @PostMapping("/add/{hospitalId}")
    public Vaccine addVaccine(@RequestBody Vaccine vaccine, @PathVariable Long hospitalId) {
        return vaccineService.saveVaccine(vaccine, hospitalId);
    }

    @GetMapping("/all")
    public List<Vaccine> getAllVaccines() {
        return vaccineService.getAllVaccines();
    }
    @GetMapping("/{id}")
    public Vaccine getVaccine(@PathVariable Long id) {
        return vaccineService.getVaccineById(id);
    }
    @GetMapping("/hospital/{hospitalId}")
    public List<Vaccine> getByHospital(@PathVariable Long hospitalId) {
        return vaccineService.getVaccinesByHospital(hospitalId);
    }
    @PutMapping("/update/{id}")
    public Vaccine update(@PathVariable Long id, @RequestBody Vaccine vaccine) {
        return vaccineService.updateVaccine(id, vaccine);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        vaccineService.deleteVaccine(id);
        return "Deleted Successfully";
    }
    @GetMapping("/search/{name}")
    public List<Vaccine> searchVaccine(@PathVariable String name) {
        return vaccineService.searchByName(name);
    }


}
