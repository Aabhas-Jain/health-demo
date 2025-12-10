package com.example.health.controller;

import com.example.health.model.Patient;
import com.example.health.model.Visit;
import com.example.health.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    @Autowired
    public PatientController(PatientService service) {
        this.service = service;
    }

    // POST - Create Patient
    @PostMapping
    public ResponseEntity<Patient> create(@RequestBody Patient patient) {
        Patient created = service.create(patient);
        return ResponseEntity.created(URI.create("/api/patients/" + created.getId())).body(created);
    }

    // GET - Get Patient by ID
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getById(@PathVariable("id") Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT - Update Entire Patient Object
    @PutMapping("/{id}")
    public ResponseEntity<Patient> update(@PathVariable("id") Long id,
                                          @RequestBody Patient updated) {
        try {
            Patient saved = service.update(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH - Update Only Age
    @PatchMapping("/{id}/age")
    public ResponseEntity<Patient> updateAge(@PathVariable("id") Long id,
                                             @RequestParam(name = "age") Integer age) {
        return service.getById(id).map(existing -> {
            existing.setAge(age);
            Patient updated = service.update(id, existing);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE - Delete Patient by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // GET - Search with Pagination
    // Example: /api/patients?name=ali&page=0&size=5&sortBy=name
    @GetMapping
    public Page<Patient> search(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sortBy", defaultValue = "id") String sortBy
    ) {
        return service.search(name, page, size, sortBy);
    }

    // GET - Join Query: Fetch Visits by Patient Name
    @GetMapping("/{name}/visits")
    public ResponseEntity<List<Visit>> visitsByPatientName(@PathVariable("name") String name) {
        List<Visit> visits = service.getVisitsByPatientName(name);
        return ResponseEntity.ok(visits);
    }

    // POST - Add a Visit for Patient
    @PostMapping("/{id}/visits")
    public ResponseEntity<Visit> addVisit(@PathVariable("id") Long id,
                                          @RequestParam(name = "notes") String notes) {
        Visit visit = service.addVisit(id, notes);
        return ResponseEntity.ok(visit);
    }

    // GET - Call External API
    @GetMapping("/ping-google")
    public ResponseEntity<String> pingGoogle() {
        String result = service.pingGoogle();
        return ResponseEntity.ok(result);
    }
}