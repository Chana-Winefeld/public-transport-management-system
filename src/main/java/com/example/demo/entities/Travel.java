package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
@AllArgsConstructor 
@Entity
@Table(name = "travels")
public class Travel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // קוד נסיעה (PK) 

    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus; // קוד אוטובוס (FK) 

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver; // קוד נהג (FK) 

    @ManyToOne
    @JoinColumn(name = "line_id")
    private Line line; // קוד קו (FK) 

    private LocalTime departureTime; // זמן יציאה 

    public Travel() {}

    public Travel(Bus bus, Driver driver, Line line, LocalTime departureTime) {
        this.bus = bus;
        this.driver = driver;
        this.line = line;
        this.departureTime = departureTime;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public Bus getBus() { return bus; }
    public void setBus(Bus bus) { this.bus = bus; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public Line getLine() { return line; }
    public void setLine(Line line) { this.line = line; }
    public LocalTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalTime departureTime) { this.departureTime = departureTime; }
}