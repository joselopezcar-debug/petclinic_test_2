package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Visit;

import java.util.List;

public interface VisitService {

    List<Visit> findAll();

    Visit findById(Long id);

    Visit create(Visit visit);

    Visit update(Long id, Visit visit);

    void delete(Long id);
}
