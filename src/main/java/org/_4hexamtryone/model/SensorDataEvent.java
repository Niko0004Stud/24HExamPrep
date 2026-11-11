package org._4hexamtryone.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class SensorDataEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "sensorDataEvent", cascade = CascadeType.ALL)
    private List<SensorData> sensorDataList = new ArrayList<>();

    public SensorDataEvent(List<SensorData> sensorDataList) {
        this.sensorDataList = sensorDataList;
    }

    public SensorDataEvent() {}

    public Long getDataCount(){
        return (long) sensorDataList.size();
    }
}
