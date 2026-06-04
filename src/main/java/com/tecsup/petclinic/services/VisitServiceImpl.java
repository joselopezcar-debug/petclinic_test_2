package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Visit;
import com.tecsup.petclinic.repositories.VisitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitServiceImpl implements VisitService {

    private final VisitRepository repository;

    public VisitServiceImpl(VisitRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Visit> findAll() {
        return repository.findAll();
    }

    @Override
    public Visit findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Visit create(Visit visit) {
        return repository.save(visit);
    }

    @Override
    public Visit update(Long id, Visit visit) {

        Visit current = repository.findById(id).orElse(null);

        if (current == null) {
            return null;
        }

        current.setVisitDate(visit.getVisitDate());
        current.setDescription(visit.getDescription());

        return repository.save(current);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
