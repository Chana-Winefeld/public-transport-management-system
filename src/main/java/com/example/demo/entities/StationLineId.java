package com.example.demo.entities;

import java.io.Serializable;
import java.util.Objects;

// מחלקה זו מייצגת את המפתח המורכב
public class StationLineId implements Serializable {
    private Long lineId;
    private Long stationId;

    public StationLineId() {}

    public StationLineId(Long lineId, Long stationId) {
        this.lineId = lineId;
        this.stationId = stationId;
    }

    // חובה ב-Composite Key להוסיף equals ו-hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StationLineId that = (StationLineId) o;
        return Objects.equals(lineId, that.lineId) && Objects.equals(stationId, that.stationId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lineId, stationId);
    }
}