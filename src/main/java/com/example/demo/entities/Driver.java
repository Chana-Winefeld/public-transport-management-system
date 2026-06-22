package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
@AllArgsConstructor 
@Entity
@Table(name = "drivers")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private double rating; 

    public Driver() {}

    public Driver(String name, String phone, double rating) {
        this.name = name;
        this.phone = phone;
        this.rating = rating;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}