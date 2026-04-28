package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.Vaccine;
import com.example.ProjectBackend.Entity.VaccineSchedule;
import com.example.ProjectBackend.Repository.VaccineRepository;
import com.example.ProjectBackend.Repository.VaccineScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VaccineScheduleService {
    @Autowired
    private VaccineScheduleRepository scheduleRepository;
    @Autowired
    private VaccineRepository vaccineRepository;


    public VaccineScheduleService(VaccineScheduleRepository scheduleRepository, VaccineRepository vaccineRepository) {
        this.scheduleRepository = scheduleRepository;
        this.vaccineRepository = vaccineRepository;
    }

    public VaccineSchedule addSchedule(VaccineSchedule schedule, Long vaccineId) {
        Vaccine vaccine = vaccineRepository.findById(vaccineId)
                .orElseThrow(() -> new RuntimeException("Vaccine not found"));

        schedule.setVaccine(vaccine);
        return scheduleRepository.save(schedule);
    }

    public List<VaccineSchedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public VaccineSchedule getScheduleById(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
    }
    public List<VaccineSchedule> getSchedulesByVaccine(Long vaccineId) {
        return scheduleRepository.findByVaccineId(vaccineId);
    }
    public VaccineSchedule updateSchedule(Long id, VaccineSchedule updated) {
        VaccineSchedule schedule = getScheduleById(id);

        schedule.setScheduleInfo(updated.getScheduleInfo());

        return scheduleRepository.save(schedule);
    }


    public void deleteSchedule(Long id) {
        scheduleRepository.deleteById(id);
    }

}
