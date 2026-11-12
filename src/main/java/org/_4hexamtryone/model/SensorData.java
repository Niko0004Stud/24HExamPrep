package org._4hexamtryone.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class SensorData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String readingId;
    private String sensorId;

    @ManyToOne
    private SensorDataEvent sensorDataEvent;

    @Embedded
    private SensorLocation sensorLocation;

    private Double estimatedDistanceToEpicenterKm;
    private Double estimatedMagnitude;
    private LocalDateTime recordedAt;

    public SensorData(String readingId, String sensorId,
                      SensorLocation sensorLocation,
                      Double estimatedDistanceToEpicenterKm,
                      Double estimatedMagnitude,
                      LocalDateTime recordedAt) {
        this.readingId = readingId;
        this.sensorId = sensorId;
        this.sensorLocation = sensorLocation;
        this.estimatedDistanceToEpicenterKm = estimatedDistanceToEpicenterKm;
        this.estimatedMagnitude = estimatedMagnitude;
        this.recordedAt = recordedAt;
    }

    public SensorData(){}

    public void setSensorDataEvent(SensorDataEvent sensorDataEvent) {
        this.sensorDataEvent = sensorDataEvent;
    }
}