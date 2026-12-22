package org._4hexamtryone.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="seismic_readings")
public class SeismicReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String readingId;
    String sensorId;

    @Embedded
    SensorLocation location;

    Double estimatedDistanceToEpicenterKm;
    Double estimatedMagnitude;
    LocalDateTime recordedAt;

    public SeismicReading(){}

    public SeismicReading(String readingId, String sensorId,
                          SensorLocation location, Double estimatedDistanceToEpicenterKm,
                          Double estimatedMagnitude, LocalDateTime recordedAt) {
        this.readingId = readingId;
        this.sensorId = sensorId;
        this.location = location;
        this.estimatedDistanceToEpicenterKm = estimatedDistanceToEpicenterKm;
        this.estimatedMagnitude = estimatedMagnitude;
        this.recordedAt = recordedAt;
    }
}
