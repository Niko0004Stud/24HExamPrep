package org._4hexamtryone.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="seismic_alarms")
public class SeismicAlarm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private AlarmStatus status;

    @Embedded
    private EpicenterLocation epicenter;

    private Double magnitude;

    @OneToMany(cascade = CascadeType.ALL)
    List<SeismicReading> readings;

    public SeismicAlarm() {
    }

    public SeismicAlarm(AlarmStatus status,
                        EpicenterLocation epicenter,
                        Double magnitude,
                        List<SeismicReading> readings) {
        this.status = status;
        this.epicenter = epicenter;
        this.magnitude = magnitude;
        this.readings = readings;
    }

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

    public List<SeismicReading> getReadings() {
        return readings;
    }
}
