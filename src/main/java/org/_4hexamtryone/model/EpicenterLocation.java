package org._4hexamtryone.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class EpicenterLocation {

    private Double latitude;
    private Double longitude;

    public EpicenterLocation(Double longitude, Double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }

    public EpicenterLocation(){}
}
