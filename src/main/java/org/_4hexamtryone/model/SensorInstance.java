package org._4hexamtryone.model;

import jakarta.persistence.*;

//@Entity
public class SensorInstance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(unique = true)
    String sensorId;

    public SensorInstance(String sensorId) {
        this.sensorId = sensorId;
    }

    public SensorInstance() {}
}
