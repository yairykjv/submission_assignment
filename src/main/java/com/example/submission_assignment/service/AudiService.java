package com.example.submission_assignment.service;

import com.example.submission_assignment.model.Audi;
import com.example.submission_assignment.repo.AudiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AudiService {

    @Autowired
    private AudiRepository repository;

    public Iterable<Audi> all() {
        return repository.findAll();
    }

    public Optional<Audi> findById(Long id) {
        return repository.findById(id);
    }

    public Audi save(Audi audi) {
        return repository.save(audi);
    }

    public void delete(Audi audi) {
        repository.delete(audi);
    }


    public List<Audi> findByPriceBetween(Double min, Double max) {
        return repository.findByPriceBetween(min, max);
    }


    public List<Audi> findByModel(String model) {
        return repository.findByModel(model);
    }
}
