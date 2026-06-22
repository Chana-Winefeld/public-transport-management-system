package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
@AllArgsConstructor 
@Entity
@Table(name = "buses")
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "license_plate")
    private String licensePlate;

    private int seats;

    public Bus() {}

    public Bus(String licensePlate, int seats) {
        this.licensePlate = licensePlate;
        this.seats = seats;
    }

    public Long getId() { return id; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
}