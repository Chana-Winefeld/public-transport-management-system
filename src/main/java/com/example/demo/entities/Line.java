package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
@AllArgsConstructor 
@Entity
@Table(name = "lines")
public class Line {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number; // מספר הקו (למשל "402")
    private String source; // עיר מוצא
    private String destination; // עיר יעד

    public Line() {}

    public Line(String number, String source, String destination) {
        this.number = number;
        this.source = source;
        this.destination = destination;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}