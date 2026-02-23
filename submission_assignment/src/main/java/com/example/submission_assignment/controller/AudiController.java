package com.example.submission_assignment.controller;

import com.example.submission_assignment.dto.AudiIn;
import com.example.submission_assignment.model.Audi;
import com.example.submission_assignment.service.AudiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/audi")
public class AudiController {

    @Autowired
    AudiService audiService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllAudi() {
        return new ResponseEntity<>(audiService.all(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOneAudi(@PathVariable Long id) {
        return new ResponseEntity<>(audiService.findById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> insertAudi(@RequestBody AudiIn audiIn) {
        Audi audi = audiIn.toAudi(audiIn);
        audi = audiService.save(audi);
        return new ResponseEntity<>(audi, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAudi(@PathVariable Long id, @RequestBody AudiIn audiIn) {
        Optional<Audi> dbAudi = audiService.findById(id);
        audiIn.updateAudi(dbAudi.get());
        Audi updatedAudi = audiService.save(dbAudi.get());
        return new ResponseEntity<>(updatedAudi, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAudi(@PathVariable Long id) {
        Optional<Audi> dbAudi = audiService.findById(id);
        audiService.delete(dbAudi.get());
        return new ResponseEntity<>("DELETED", HttpStatus.OK);
    }
}
