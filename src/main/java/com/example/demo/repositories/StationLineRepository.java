package com.example.demo.repositories;

import com.example.demo.entities.StationLine;
import com.example.demo.entities.StationLineId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StationLineRepository extends JpaRepository<StationLine, StationLineId> {
    // שים לב שכאן המפתח הוא StationLineId כי הוא מורכב
}