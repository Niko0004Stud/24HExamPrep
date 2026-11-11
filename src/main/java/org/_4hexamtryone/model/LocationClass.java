package org._4hexamtryone.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class LocationClass {

    private Double latitude;
    private Double longitude;

    public LocationClass(Double latitude, Double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public LocationClass(){}
}
