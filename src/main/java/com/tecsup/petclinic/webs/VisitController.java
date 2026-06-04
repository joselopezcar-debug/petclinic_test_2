package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.entities.Visit;
import com.tecsup.petclinic.services.VisitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visits")
public class VisitController {

    private final VisitService service;

    public VisitController(VisitService service) {
        this.service = service;
    }

    @GetMapping
    public List<Visit> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Visit> findById(@PathVariable Long id) {

        Visit visit = service.findById(id);

        if (visit == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(visit);
    }

    @PostMapping
    public ResponseEntity<Visit> create(@RequestBody Visit visit) {
        return ResponseEntity.status(201)
                .body(service.create(visit));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Visit> update(
            @PathVariable Long id,
            @RequestBody Visit visit) {

        Visit updated = service.update(id, visit);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        Visit visit = service.findById(id);

        if (visit == null) {
            return ResponseEntity.notFound().build();
        }

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}
