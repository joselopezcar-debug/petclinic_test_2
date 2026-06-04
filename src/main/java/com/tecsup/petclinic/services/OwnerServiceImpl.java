package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Owner;
import com.tecsup.petclinic.repositories.OwnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository repository;

    public OwnerServiceImpl(OwnerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Owner> findAll() {
        return repository.findAll();
    }

    @Override
    public Owner findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Owner create(Owner owner) {
        return repository.save(owner);
    }

    @Override
    public Owner update(Long id, Owner owner) {

        Owner current = repository.findById(id).orElse(null);

        if(current == null)
            return null;

        current.setFirstName(owner.getFirstName());
        current.setLastName(owner.getLastName());
        current.setAddress(owner.getAddress());
        current.setCity(owner.getCity());
        current.setTelephone(owner.getTelephone());

        return repository.save(current);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
