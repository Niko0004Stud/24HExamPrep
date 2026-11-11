package org._4hexamtryone.model;

import jakarta.persistence.*;
import org.hibernate.annotations.EmbeddedColumnNaming;

import java.util.List;

@Entity
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Embedded
    //@EmbeddedColumnNaming("quake_")
    private LocationClass epicenterLocation;

    /*@OneToMany
    private List<SensorData> sensorDataForAlert;*/

    public Alert(Status status, LocationClass epicenterLocation/*, List<SensorData> sensorDataForAlert*/) {
        this.status = status;
        this.epicenterLocation = epicenterLocation;
        //this.sensorDataForAlert = sensorDataForAlert;
    }

    public Alert(){}
}
