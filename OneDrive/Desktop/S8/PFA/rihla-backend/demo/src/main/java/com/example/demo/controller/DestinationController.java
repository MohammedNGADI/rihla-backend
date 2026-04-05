package com.example.demo.controller;

import com.example.demo.model.Destination;
import com.example.demo.repository.DestinationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
@CrossOrigin(origins = "*")
public class DestinationController {

    @Autowired
    private DestinationRepository destinationRepository;

    @GetMapping
    public List<Destination> getAllDestination() {

        return destinationRepository.findAll();

    }

    @PostMapping
    public Destination creeDestination(@RequestBody Destination destination) {

        return destinationRepository.save(destination);
    }
}
