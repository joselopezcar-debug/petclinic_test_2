package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.services.SpecialtyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/specialties")
public class SpecialtyController {

    private final SpecialtyService service;

    public SpecialtyController(SpecialtyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Specialty> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Specialty> findById(@PathVariable Integer id) {

        Specialty specialty = service.findById(id);

        if (specialty == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(specialty);
    }

    @PostMapping
    public ResponseEntity<Specialty> create(@RequestBody Specialty specialty) {
        return ResponseEntity.status(201)
                .body(service.create(specialty));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Specialty> update(
            @PathVariable Integer id,
            @RequestBody Specialty specialty) {

        Specialty updated = service.update(id, specialty);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        Specialty specialty = service.findById(id);

        if (specialty == null) {
            return ResponseEntity.notFound().build();
        }

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}
