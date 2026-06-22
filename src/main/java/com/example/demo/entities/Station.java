package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
@AllArgsConstructor 
@Entity
@Table(name = "stations")
public class Station {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Station() {}

    public Station(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}