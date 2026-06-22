package com.example.demo.controllers;

import com.example.demo.entities.Line;
import com.example.demo.entities.StationLine;
import com.example.demo.repositories.LineRepository;
import com.example.demo.repositories.StationLineRepository;
import com.example.demo.repositories.StationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lines")
public class LineController {

    @Autowired private LineRepository lineRepository;
    @Autowired private StationLineRepository stationLineRepository;
    @Autowired private StationRepository stationRepository;

    @GetMapping
    public List<Line> getAll() { 
        return lineRepository.findAll(); 
    }

    @PostMapping
    public Line create(@RequestBody Line line) { 
        return lineRepository.save(line); 
    }

    @PostMapping("/{lineId}/add-station/{stationId}/{order}")
    public String addStationToLine(@PathVariable Long lineId, @PathVariable Long stationId, @PathVariable int order) {
        // בדיקה אם הקשר כבר קיים
        StationLine existingLink = stationLineRepository.findAll().stream()
                .filter(sl -> sl.getLine().getId().equals(lineId) && sl.getStation().getId().equals(stationId))
                .findFirst()
                .orElse(null);

        List<StationLine> stations = stationLineRepository.findAll().stream()
                .filter(sl -> sl.getLine().getId().equals(lineId))
                .toList();

        // הזזת תחנות
        for (StationLine sl : stations) {
            if (sl.getStationOrder() >= order) {
                sl.setStationOrder(sl.getStationOrder() + 1);
                stationLineRepository.save(sl);
            }
        }

        if (existingLink != null) {
            existingLink.setStationOrder(order);
            stationLineRepository.save(existingLink);
            return "Updated existing station order";
        } else {
            StationLine newSl = new StationLine();
            newSl.setLine(lineRepository.findById(lineId).get());
            newSl.setStation(stationRepository.findById(stationId).get());
            newSl.setStationOrder(order);
            stationLineRepository.save(newSl);
            return "Added new station to route";
        }
    } 

    @DeleteMapping("/{lineId}/remove-station/{stationId}")
    public String removeStation(@PathVariable Long lineId, @PathVariable Long stationId) {
        StationLine toRemove = stationLineRepository.findAll().stream()
                .filter(sl -> sl.getLine().getId().equals(lineId) && sl.getStation().getId().equals(stationId))
                .findFirst()
                .orElse(null);

        if (toRemove == null) return "Station not found in line";

        int removedOrder = toRemove.getStationOrder();
        stationLineRepository.delete(toRemove);

        List<StationLine> stations = stationLineRepository.findAll().stream()
                .filter(sl -> sl.getLine().getId().equals(lineId))
                .toList();

        for (StationLine sl : stations) {
            if (sl.getStationOrder() > removedOrder) {
                sl.setStationOrder(sl.getStationOrder() - 1);
                stationLineRepository.save(sl);
            }
        }
        return "Station removed and route updated";
    }
}