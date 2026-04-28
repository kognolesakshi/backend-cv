package com.example.ProjectBackend.Repository;

import com.example.ProjectBackend.Entity.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {
}
