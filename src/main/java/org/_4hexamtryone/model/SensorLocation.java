package org._4hexamtryone.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class SensorLocation {

    private Double latitude;
    private Double longitude;

    public SensorLocation(Double langitude, Double longitude) {
        this.latitude = langitude;
        this.longitude = longitude;
    }

    public SensorLocation() { }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }
}
