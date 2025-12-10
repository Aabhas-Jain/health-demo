package com.example.health.repo;

import com.example.health.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    // search by name containing (case-insensitive) with pagination
    Page<Patient> findByNameIgnoreCaseContaining(String name, Pageable pageable);
}