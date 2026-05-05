package com.example.ProjectBackend.Repository;

import com.example.ProjectBackend.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository <Appointment, Long> {
}
