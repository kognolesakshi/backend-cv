package com.example.ProjectBackend.Repository;

import com.example.ProjectBackend.Entity.VaccineSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface VaccineScheduleRepository extends JpaRepository<VaccineSchedule,Long> {
    List<VaccineSchedule> findByVaccineId(Long vaccineId);
}
