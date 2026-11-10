package org._4hexamtryone.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class SensorData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    String readingId;

    @ManyToOne(cascade = CascadeType.ALL)
    SensorInstance sensorInstance;

    @ManyToOne(cascade = CascadeType.ALL)
    SensorLocation sensorLocation;

    Double estimatedDistanceToEpicenterKm;
    Double estimatedMagnitude;
    LocalDateTime recordedAt;

    public SensorData(String readingId, SensorInstance sensorInstance,
                      SensorLocation sensorLocation,
                      Double estimatedDistanceToEpicenterKm,
                      Double estimatedMagnitude,
                      LocalDateTime recordedAt) {
        this.readingId = readingId;
        this.sensorInstance = sensorInstance;
        this.sensorLocation = sensorLocation;
        this.estimatedDistanceToEpicenterKm = estimatedDistanceToEpicenterKm;
        this.estimatedMagnitude = estimatedMagnitude;
        this.recordedAt = recordedAt;
    }

    public SensorData(){}
}