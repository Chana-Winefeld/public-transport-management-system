package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Data // מייצר אוטומטית את כל ה-Getters וה-Setters
@NoArgsConstructor
@AllArgsConstructor
@IdClass(StationLineId.class)
public class StationLine {

    @Id
    private Long lineId;

    @Id
    private Long stationId;

    private int stationOrder; // מספר התחנה במסלול (1, 2, 3...)

    // קישור לישות Line - מאפשר ל-Controller לגשת למידע על הקו
    @ManyToOne
    @JoinColumn(name = "lineId", insertable = false, updatable = false)
    private Line line;

    // קישור לישות Station - מאפשר ל-Controller לגשת למידע על התחנה
    @ManyToOne
    @JoinColumn(name = "stationId", insertable = false, updatable = false)
    private Station station;
    
}