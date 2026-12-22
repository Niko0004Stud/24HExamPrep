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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReadingId() {
        return readingId;
    }

    public void setReadingId(String readingId) {
        this.readingId = readingId;
    }

    public String getSensorId() {
        return sensorId;
    }

    public void setSensorId(String sensorId) {
        this.sensorId = sensorId;
    }

    public SensorLocation getLocation() {
        return location;
    }

    public void setLocation(SensorLocation location) {
        this.location = location;
    }

    public Double getEstimatedDistanceToEpicenterKm() {
        return estimatedDistanceToEpicenterKm;
    }

    public void setEstimatedDistanceToEpicenterKm(Double estimatedDistanceToEpicenterKm) {
        this.estimatedDistanceToEpicenterKm = estimatedDistanceToEpicenterKm;
    }

    public Double getEstimatedMagnitude() {
        return estimatedMagnitude;
    }

    public void setEstimatedMagnitude(Double estimatedMagnitude) {
        this.estimatedMagnitude = estimatedMagnitude;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }
}
