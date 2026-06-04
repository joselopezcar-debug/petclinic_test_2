package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.repositories.SpecialtyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecialtyServiceImpl implements SpecialtyService {

    private final SpecialtyRepository repository;

    public SpecialtyServiceImpl(SpecialtyRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Specialty> findAll() {
        return repository.findAll();
    }

    @Override
    public Specialty findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Specialty create(Specialty specialty) {
        return repository.save(specialty);
    }

    @Override
    public Specialty update(Integer id, Specialty specialty) {

        Specialty current = repository.findById(id).orElse(null);

        if (current == null) {
            return null;
        }

        current.setName(specialty.getName());

        return repository.save(current);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
