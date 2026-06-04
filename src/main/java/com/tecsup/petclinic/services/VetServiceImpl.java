package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.repositories.VetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VetServiceImpl implements VetService {

    private final VetRepository repository;

    public VetServiceImpl(VetRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Vet> findAll() {
        return repository.findAll();
    }

    @Override
    public Vet findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Vet create(Vet vet) {
        return repository.save(vet);
    }

    @Override
    public Vet update(Integer id, Vet vet) {

        Vet current = repository.findById(id).orElse(null);

        if(current == null)
            return null;

        current.setFirstName(vet.getFirstName());
        current.setLastName(vet.getLastName());

        return repository.save(current);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
