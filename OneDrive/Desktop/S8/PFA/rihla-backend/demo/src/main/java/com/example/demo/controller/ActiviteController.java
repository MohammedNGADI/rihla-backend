package com.example.demo.controller;

import com.example.demo.model.Activite;
import com.example.demo.repository.ActiviteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/activites")
@CrossOrigin(origins = "*")
public class ActiviteController {

    @Autowired
    private ActiviteRepository activiteRepository;

    @GetMapping
    public List<Activite> getAllActivites() {

        return activiteRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Activite> creeActivite(@RequestBody Activite activite) {

        return ResponseEntity.ok(activiteRepository.save(activite));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Activite> getActiviteById(@PathVariable Long id) {
        return activiteRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

}
