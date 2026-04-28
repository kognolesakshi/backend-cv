package com.example.ProjectBackend.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String hospitalName;
    private String email;
    private Long mobile;
    private Integer doctorKnowledge;
    private Integer nurseKnowledge;
    private Integer waitingTime;
    private Integer hygiene;

    @Column(columnDefinition = "TEXT")
    private String message;

    private LocalDateTime createdAt;


    public Feedback(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getMobile() {
        return mobile;
    }

    public void setMobile(Long mobile) {
        this.mobile = mobile;
    }

    public Integer getDoctorKnowledge() {
        return doctorKnowledge;
    }

    public void setDoctorKnowledge(Integer doctorKnowledge) {
        this.doctorKnowledge = doctorKnowledge;
    }

    public Integer getNurseKnowledge() {
        return nurseKnowledge;
    }

    public void setNurseKnowledge(Integer nurseKnowledge) {
        this.nurseKnowledge = nurseKnowledge;
    }

    public Integer getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(Integer waitingTime) {
        this.waitingTime = waitingTime;
    }

    public Integer getHygiene() {
        return hygiene;
    }

    public void setHygiene(Integer hygiene) {
        this.hygiene = hygiene;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}