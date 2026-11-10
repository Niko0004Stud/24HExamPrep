package org._4hexamtryone.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SensorLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    Double latitude;
    Double Longitude;

    public SensorLocation(Double latitude, Double longitude) {
        this.latitude = latitude;
        Longitude = longitude;
    }

    public SensorLocation(){}
}
