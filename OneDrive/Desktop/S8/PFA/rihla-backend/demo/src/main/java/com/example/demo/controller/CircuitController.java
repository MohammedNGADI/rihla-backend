package com.example.demo.controller;

import com.example.demo.model.Circuit;
import com.example.demo.repository.CircuitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/circuits")
@CrossOrigin(origins = "*")
public class CircuitController {

    @Autowired
    private CircuitRepository circuitRepository;

    @GetMapping
    public List<Circuit> getAllCircuits() {
        return circuitRepository.findAll();

    }

    @PostMapping
    public Circuit creeCircuit(@RequestBody Circuit circuit) {
        return circuitRepository.save(circuit);
    }

}
