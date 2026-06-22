package com.example.demo.controllers;

import com.example.demo.entities.Travel;
import com.example.demo.entities.StationLine;
import com.example.demo.repositories.TravelRepository;
import com.example.demo.repositories.StationLineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/travels")
public class TravelController {

    @Autowired private TravelRepository travelRepository;
    @Autowired private StationLineRepository stationLineRepository;

    @GetMapping
    public List<Travel> getAll() { return travelRepository.findAll(); }

    // פונקציה ליצירת נסיעה  
    @PostMapping
    public Travel create(@RequestBody Travel travel) { return travelRepository.save(travel); }

    //  חיפוש לפי תחנה: מתי הקו יגיע לתחנה 
    @GetMapping("/arrival-time")
    public String getArrivalTime(@RequestParam Long lineId, @RequestParam Long stationId) {
        List<Travel> travels = travelRepository.findAll().stream()
                .filter(t -> t.getLine().getId().equals(lineId))
                .toList();

        StationLine stationOrder = stationLineRepository.findAll().stream()
                .filter(sl -> sl.getLine().getId().equals(lineId) && sl.getStation().getId().equals(stationId))
                .findFirst()
                .orElse(null);

        if (travels.isEmpty() || stationOrder == null) return "לא נמצאה נסיעה או תחנה מתאימה";

        int minutesToAdd = stationOrder.getStationOrder() - 1; // הנחת דקה בין תחנה לתחנה [cite: 12]
        LocalTime departureTime = travels.get(0).getDepartureTime();
        LocalTime arrivalTime = departureTime.plusMinutes(minutesToAdd);

        return "האוטובוס צפוי להגיע בשעה: " + arrivalTime;
    }

    //  מידע על מיקום האוטובוסים לאורך ציר הנסיעה (לפי זמן נוכחי) 
    @GetMapping("/bus-locations/{lineId}")
    public List<String> getBusLocations(@PathVariable Long lineId) {
        LocalTime now = LocalTime.now();
        return travelRepository.findAll().stream()
                .filter(t -> t.getLine().getId().equals(lineId))
                .filter(t -> now.isAfter(t.getDepartureTime()) && now.isBefore(t.getDepartureTime().plusMinutes(60)))
                .map(t -> {
                    long minutesPassed = java.time.Duration.between(t.getDepartureTime(), now).toMinutes();
                    return "אוטובוס מספר " + t.getBus().getId() + " נמצא כרגע באזור תחנה מספר " + (minutesPassed + 1);
                })
                .collect(Collectors.toList());
    }

    // קבלת כל תחנות הקו 
    @GetMapping("/line-stations/{lineId}")
    public List<String> getLineStations(@PathVariable Long lineId) {
        return stationLineRepository.findAll().stream()
                .filter(sl -> sl.getLine().getId().equals(lineId))
                .sorted(Comparator.comparingInt(StationLine::getStationOrder))
                .map(sl -> "תחנה " + sl.getStationOrder() + ": " + sl.getStation().getName())
                .collect(Collectors.toList());
    }

    // לוחות זמנים: חיפוש נסיעות בשעה מסוימת 
    @GetMapping("/schedule/{hour}")
    public List<Travel> getTravelsByHour(@PathVariable int hour) {
        return travelRepository.findAll().stream()
                .filter(t -> t.getDepartureTime().getHour() == hour)
                .collect(Collectors.toList());
    }

    // לוחות זמנים: הנסיעה האחרונה ביום 
    @GetMapping("/last-trip/{lineId}")
    public Travel getLastTrip(@PathVariable Long lineId) {
        return travelRepository.findAll().stream()
                .filter(t -> t.getLine().getId().equals(lineId))
                .max(Comparator.comparing(Travel::getDepartureTime))
                .orElse(null);
    }
}