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
@CrossOrigin
@RequestMapping("/api/audi")
public class AudiController {

    @Autowired
    private AudiService audiService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllAudi() {
        return ResponseEntity.ok(audiService.all());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOneAudi(@PathVariable Long id) {
        Optional<Audi> audi = audiService.findById(id);

        if (audi.isPresent()) {
            return ResponseEntity.ok(audi.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Audi not found");
    }

    @PostMapping
    public ResponseEntity<?> insertAudi(@RequestBody AudiIn audiIn) {
        Audi audi = audiService.save(audiIn.toAudi(audiIn));
        return ResponseEntity.status(HttpStatus.CREATED).body(audi);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAudi(@PathVariable Long id,
                                        @RequestBody AudiIn audiIn) {

        Optional<Audi> dbAudi = audiService.findById(id);

        if (dbAudi.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Audi not found");
        }

        audiIn.updateAudi(dbAudi.get());
        Audi updatedAudi = audiService.save(dbAudi.get());

        return ResponseEntity.ok(updatedAudi);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAudi(@PathVariable Long id) {

        Optional<Audi> dbAudi = audiService.findById(id);

        if (dbAudi.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Audi not found");
        }

        audiService.delete(dbAudi.get());
        return ResponseEntity.ok("DELETED");
    }


    @GetMapping("/price")
    public ResponseEntity<?> getByPriceRange(@RequestParam Double min,
                                             @RequestParam Double max) {

        return ResponseEntity.ok(
                audiService.findByPriceBetween(min, max)
        );
    }


    @GetMapping("/model/{model}")
    public ResponseEntity<?> getByModel(@PathVariable String model) {

        return ResponseEntity.ok(
                audiService.findByModel(model)
        );
    }
}
