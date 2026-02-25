package com.example.submission_assignment.repo;

import com.example.submission_assignment.model.Audi;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AudiRepository extends CrudRepository<Audi, Long> {

    List<Audi> findByModel(String model);


    List<Audi> findByPriceBetween(Double min, Double max);
}

