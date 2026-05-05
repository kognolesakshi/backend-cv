package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.Company;
import com.example.ProjectBackend.Entity.Hospital;
import com.example.ProjectBackend.Entity.Vaccine;
import com.example.ProjectBackend.Repository.CompanyRepository;
import com.example.ProjectBackend.Repository.HospitalRepository;
import com.example.ProjectBackend.Repository.VaccineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VaccineService {
    @Autowired
    private VaccineRepository vaccineRepository;
    @Autowired
    private HospitalRepository hospitalRepository;
    @Autowired
    private CompanyRepository companyRepository;

    public Vaccine saveVaccine(Vaccine vaccine, Long hospitalId) {
        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() -> new RuntimeException("Hospital not found"));

        if (vaccine.getCompany() != null &&
                vaccine.getCompany().getId() != null) {

            Company company = companyRepository.findById(vaccine.getCompany().getId())
                    .orElseThrow(() -> new RuntimeException("Company not found"));

            vaccine.setCompany(company);
            vaccine.setCompanyName(company.getName());
        }

        vaccine.setHospital(hospital);

        return vaccineRepository.save(vaccine);
    }


    public List<Vaccine> getAllVaccines() {
        return vaccineRepository.findAll();
    }

    public Vaccine getVaccineById(Long id) {
        return vaccineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaccine not found"));
    }

    public List<Vaccine> getVaccinesByHospital(Long hospitalId) {
        return vaccineRepository.findByHospitalId(hospitalId);
    }


    public Vaccine updateVaccine(Long id, Vaccine updatedVaccine) {
        Vaccine vaccine = getVaccineById(id);

        vaccine.setName(updatedVaccine.getName());

        if (updatedVaccine.getCompany() != null &&
                updatedVaccine.getCompany().getId() != null) {

            Company company = companyRepository
                    .findById(updatedVaccine.getCompany().getId())
                    .orElseThrow(() -> new RuntimeException("Company not found"));

            vaccine.setCompany(company);

            vaccine.setCompanyName(company.getName());
        }

        vaccine.setMfgDate(updatedVaccine.getMfgDate());
        vaccine.setExpiryDate(updatedVaccine.getExpiryDate());
        vaccine.setWeekInfo(updatedVaccine.getWeekInfo());
        vaccine.setPrice(updatedVaccine.getPrice());

        return vaccineRepository.save(vaccine);
    }
    public List<Vaccine> searchByName(String name) {
        return vaccineRepository.findByNameContainingIgnoreCase(name);
    }

    public void deleteVaccine(Long id) {
        vaccineRepository.deleteById(id);
    }
}
