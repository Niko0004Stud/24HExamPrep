package org._4hexamtryone.model;

import jakarta.persistence.*;

@Embeddable
public class SensorLocation {

    Double latitude;
    Double Longitude;

    public SensorLocation(Double latitude, Double longitude) {
        this.latitude = latitude;
        Longitude = longitude;
    }

    public SensorLocation(){}
}
