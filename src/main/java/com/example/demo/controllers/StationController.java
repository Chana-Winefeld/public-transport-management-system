package com.example.demo.controllers;
import com.example.demo.entities.Station;
import com.example.demo.repositories.StationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stations")
public class StationController {
    @Autowired private StationRepository stationRepository;
    @GetMapping public List<Station> getAll() { return stationRepository.findAll(); }
    @PostMapping public Station create(@RequestBody Station station) { return stationRepository.save(station); }
}