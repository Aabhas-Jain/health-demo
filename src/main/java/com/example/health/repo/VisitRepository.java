package com.example.health.repo;

import com.example.health.model.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Long> {

    // sample join query: fetch visits with patient name (JPQL)
    @Query("select v from Visit v join v.patient p where lower(p.name) = lower(?1)")
    List<Visit> findVisitsByPatientName(String patientName);
}