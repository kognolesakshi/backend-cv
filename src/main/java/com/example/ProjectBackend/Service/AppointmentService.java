package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.Appointment;
import com.example.ProjectBackend.Repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment bookAppointment(Appointment appointment) {
        appointment.setStatus("Pending");
        return appointmentRepository.save(appointment);
    }

    // Get All Appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // Approve Appointment
    public Appointment approveAppointment(Long id) {
        Optional<Appointment> optional = appointmentRepository.findById(id);

        if (optional.isPresent()) {
            Appointment appointment = optional.get();
            appointment.setStatus("Approved");
            return appointmentRepository.save(appointment);
        }

        return null;
    }

    // Reject Appointment
    public Appointment rejectAppointment(Long id) {
        Optional<Appointment> optional = appointmentRepository.findById(id);

        if (optional.isPresent()) {
            Appointment appointment = optional.get();
            appointment.setStatus("Rejected");
            return appointmentRepository.save(appointment);
        }

        return null;
    }

    // Complete Appointment
    public Appointment completeAppointment(Long id) {
        Optional<Appointment> optional = appointmentRepository.findById(id);

        if (optional.isPresent()) {
            Appointment appointment = optional.get();
            appointment.setStatus("Completed");
            return appointmentRepository.save(appointment);
        }

        return null;
    }
}
