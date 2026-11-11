package org._4hexamtryone.model;

import jakarta.persistence.*;
import org.hibernate.annotations.EmbeddedColumnNaming;

import java.time.LocalDateTime;

@Entity
public class SensorData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String readingId;

    /*@ManyToOne(cascade = CascadeType.ALL)
    SensorInstance sensorInstance;*/
    private String sensorId;

    @Embedded
    //@EmbeddedColumnNaming("sensor_")
    private LocationClass SensorLocation;

    private Double estimatedDistanceToEpicenterKm;
    private Double estimatedMagnitude;
    private LocalDateTime recordedAt;

    public SensorData(String readingId, String sensorId,
                      LocationClass sensorLocation,
                      Double estimatedDistanceToEpicenterKm,
                      Double estimatedMagnitude,
                      LocalDateTime recordedAt) {
        this.readingId = readingId;
        this.sensorId = sensorId;
        this.SensorLocation = sensorLocation;
        this.estimatedDistanceToEpicenterKm = estimatedDistanceToEpicenterKm;
        this.estimatedMagnitude = estimatedMagnitude;
        this.recordedAt = recordedAt;
    }

    public SensorData(){}
}