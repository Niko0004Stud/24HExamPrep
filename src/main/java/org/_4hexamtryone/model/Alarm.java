package org._4hexamtryone.model;

import jakarta.persistence.*;

@Entity
public class Alarm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private AlarmStatus status;

    @Embedded
    private EpicenterLocation epicenter;

    private Double magnitude;

    @OneToOne(cascade = CascadeType.ALL)
    private SensorDataEvent sensorDataEvent;

    public Alarm(AlarmStatus status, EpicenterLocation epicenter, Double magnitude, SensorDataEvent sensorDataEvent) {
        this.status = status;
        this.epicenter = epicenter;
        this.magnitude = magnitude;
        this.sensorDataEvent = sensorDataEvent;
    }

    public Alarm(){}

    public Long getId() {
        return id;
    }

    public AlarmStatus getStatus() {
        return status;
    }

    public EpicenterLocation getEpicenter() {
        return epicenter;
    }

    public Double getMagnitude() {
        return magnitude;
    }
}
