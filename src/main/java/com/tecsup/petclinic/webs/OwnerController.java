package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.entities.Owner;
import com.tecsup.petclinic.services.OwnerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owners")
public class OwnerController {

    private final OwnerService service;

    public OwnerController(OwnerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Owner> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Owner> findById(@PathVariable Long id) {

        Owner owner = service.findById(id);

        if(owner == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(owner);
    }

    @PostMapping
    public ResponseEntity<Owner> create(@RequestBody Owner owner) {
        return ResponseEntity.status(201)
                .body(service.create(owner));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Owner> update(
            @PathVariable Long id,
            @RequestBody Owner owner) {

        Owner updated = service.update(id, owner);

        if(updated == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        Owner owner = service.findById(id);

        if(owner == null)
            return ResponseEntity.notFound().build();

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}
