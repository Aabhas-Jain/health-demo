package com.example.health.service;

import com.example.health.model.Patient;
import com.example.health.model.Visit;
import com.example.health.repo.PatientRepository;
import com.example.health.repo.VisitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository patientRepo;
    private final VisitRepository visitRepo;
    private final RestTemplate restTemplate;

    @Autowired
    public PatientService(PatientRepository patientRepo, VisitRepository visitRepo, RestTemplate restTemplate) {
        this.patientRepo = patientRepo;
        this.visitRepo = visitRepo;
        this.restTemplate = restTemplate;
    }

    public Patient create(Patient p) {
        return patientRepo.save(p);
    }

    public Optional<Patient> getById(Long id) {
        return patientRepo.findById(id);
    }

    public Patient update(Long id, Patient updated) {
        return patientRepo.findById(id).map(p -> {
            p.setName(updated.getName());
            p.setAge(updated.getAge());
            return patientRepo.save(p);
        }).orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public void delete(Long id) {
        patientRepo.deleteById(id);
    }

    // search with pagination & sorting
    public Page<Patient> search(String name, int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        if (name == null || name.isBlank()) {
            return patientRepo.findAll(pageable);
        }
        return patientRepo.findByNameIgnoreCaseContaining(name, pageable);
    }

    // sample join query usage
    public List<Visit> getVisitsByPatientName(String patientName) {
        return visitRepo.findVisitsByPatientName(patientName);
    }

    // external API call example
    public String pingGoogle() {
        // simple GET to https://www.google.com
        ResponseEntity<String> response = restTemplate.getForEntity("https://www.google.com", String.class);
        return "google status: " + response.getStatusCodeValue() + ", length: " + (response.getBody() != null ? response.getBody().length() : 0);
    }

    // add a visit
    public Visit addVisit(Long patientId, String notes) {
        Patient p = patientRepo.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));
        Visit v = new Visit(LocalDate.now(), notes, p);
        p.getVisits().add(v);
        patientRepo.save(p);
        return v;
    }
}