package org._4hexamtryone.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class EpicenterLocation {

    private Double latitude;
    private Double longitude;

    public EpicenterLocation(Double latitude, Double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public EpicenterLocation(){}

    public Double getLongitude() {
        return longitude;
    }

    public Double getLatitude() {
        return latitude;
    }
}
