package org._4hexamtryone.controller;

import org._4hexamtryone.model.SensorData;
import org._4hexamtryone.record.SensorDataIn;
import org._4hexamtryone.service.SensorDataService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://host.docker.internal:8080")
@RestController
@RequestMapping("/api/sensor-data")
public class SensorController {
    private final SensorDataService sensorService;

    public SensorController(SensorDataService sensorService){

        this.sensorService = sensorService;
    }

    @PostMapping
    void postSensorData(@RequestBody List<SensorDataIn> sensorData){
        for (SensorDataIn s : sensorData){
            sensorService.saveSensorData(s);
        }
    }
}
