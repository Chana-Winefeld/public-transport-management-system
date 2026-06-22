package com.example.demo.controllers;

import com.example.demo.entities.Bus;
import com.example.demo.repositories.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/buses")
public class BusController {
    @Autowired private BusRepository busRepository;
    @GetMapping public List<Bus> getAll() { return busRepository.findAll(); }
    @PostMapping public Bus create(@RequestBody Bus bus) { return busRepository.save(bus); }
}