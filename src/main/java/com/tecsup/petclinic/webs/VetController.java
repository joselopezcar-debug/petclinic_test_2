package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.services.VetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vets")
public class VetController {

    private final VetService service;

    public VetController(VetService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vet> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vet> findById(@PathVariable Integer id) {

        Vet vet = service.findById(id);

        if(vet == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(vet);
    }

    @PostMapping
    public ResponseEntity<Vet> create(@RequestBody Vet vet) {
        return ResponseEntity.status(201)
                .body(service.create(vet));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vet> update(
            @PathVariable Integer id,
            @RequestBody Vet vet) {

        Vet updated = service.update(id, vet);

        if(updated == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        Vet vet = service.findById(id);

        if(vet == null)
            return ResponseEntity.notFound().build();

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}
